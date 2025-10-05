package learning.interpractice;

public class ReverseString {
    /*THREAD-1 : 1
    THREAD-2 : 2
    THREAD-3 : 3*/


    private static final int MAX_NUM = 10;
    private static final Object lock = 10;
    private static int current = 1;

    public static void main(String[] args) {
        Thread t1 = new Thread(new NumberPrint(1));
        Thread t2 = new Thread(new NumberPrint(2));
        Thread t3 = new Thread(new NumberPrint(3));
        t1.start();
        t2.start();
        t3.start();
    }

    static class NumberPrint implements Runnable {
        private final int threadId;
        private static final int NUM_THREAD = 3;

        public NumberPrint(int id) {
            this.threadId = id;
        }

        public void run() {
            while (current<=MAX_NUM){
                synchronized (lock){
                    while (current % NUM_THREAD != threadId){
                        try {
                            lock.wait();
                        }catch (InterruptedException e){
                            e.printStackTrace();
                        }
                    }
                    if(current <= MAX_NUM){
                        System.out.println("THREAD -" + threadId+ ":" + current );
                        current++;
                    }
                    lock.notifyAll();
                }
            }
        }
    }
}