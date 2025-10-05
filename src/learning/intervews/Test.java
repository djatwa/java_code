package learning.intervews;

public class Test {
    private static final Object lock1  = new Object();
    private static final Object lock2 =  new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1 has lock 1");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    ;
                }
                System.out.println("Thread 1 is wating for lock 2");
                synchronized (lock2) {
                    System.out.println("Thread 1 has lock2");
                }

            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2 has lock1");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    ;
                }
                System.out.println("Thread 2 is wating for lock 1");
                synchronized (lock1) {
                    System.out.println("Thread 2 has lock1");
                }

            }
        });
        thread1.start();
        thread2.start();

    }
}
