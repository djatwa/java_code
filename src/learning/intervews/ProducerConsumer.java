package learning.intervews;

class ProducerConsumer {
    int data;
    boolean hasdata = false;

    public synchronized void producer(int val) throws InterruptedException {
        while (hasdata) {
            wait();
        }
        hasdata = true;
        data = val;
        System.out.println("producer " + val);
        notify();
    }
    public synchronized int consumer(int val) throws InterruptedException {
        while (!hasdata){
            wait();
        }
        hasdata = false;
        System.out.println("consumer " + val);
        notify();
        return val;
    }
}
class Main{
    public static void main(String[] args) {
        ProducerConsumer producerConsumer = new ProducerConsumer();
        Thread thread = new Thread(()->{
            try{
                for (int i=0;i<5;i++){
                    producerConsumer.producer(i);
                }
            }catch (InterruptedException interruptedException){
                Thread.currentThread().interrupt();
            }
        });
        Thread thread1 = new Thread(()->{
            try{
                for (int i=0;i<5;i++){
                    producerConsumer.consumer(i);
                }
            }catch (InterruptedException interruptedException){
                Thread.currentThread().interrupt();
            }
        });
        thread.start();;
        thread1.start();
    }
}
