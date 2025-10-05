package learning.intervews;

 class Opentext {
    public static void main(String[] args) {
       SharedResources sharedResources = new SharedResources();

       Thread thread = new Thread(()->{
           try {
               for (int i = 1; i < 5; i++) {
                   sharedResources.addProduct(i);
                   //Thread.sleep(500);
               }
           }
           catch (InterruptedException e){
               Thread.currentThread().interrupt();
           }
        });
        Thread thread1 = new Thread(()->{
            try {
                for (int i = 1; i < 5; i++) {
                    sharedResources.addConsumner(i);
                    //Thread.sleep(500);
                }
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });
        thread.start();
        thread1.start();
    }
}

class SharedResources{
     private int data;
     private boolean hashdata = false;

     public synchronized void addProduct(int value) throws InterruptedException {
         while (hashdata){
             wait();
         }
         data = value;
         hashdata = true;
         System.out.println("producer the value :- "+value);
         notify();
     }

    public synchronized int addConsumner(int value) throws InterruptedException {
        while (!hashdata){
            wait();
        }
        hashdata = false;
        System.out.println("consumer the value :- "+data);
        notify();
        return data;
    }
}
