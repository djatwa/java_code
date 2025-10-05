package learning.intervews;

public class JPint2 {
    private final int n;
    private int current=1;
    public JPint2(int n){
        this.n= n;
    }
    public synchronized void fizz() throws InterruptedException {
        while (current<=n){
            while (current<=n && current %5==0 && current %3 !=0){
                wait();
            }
            if(current>n) break;
            System.out.println("fizz");
            current++;
            notifyAll();
        }
    }
    public synchronized void bizz() throws InterruptedException {
        while (current<=n){
            while (current<=n && current %3==0 && current %5 !=0){
                wait();
            }
            if(current>n) break;
            System.out.println("bizz");
            current++;
            notifyAll();
        }
    }
    public synchronized void fizzBizz() throws InterruptedException {

        while (current<=n){
            while (current<=n && current %3==0 && current %5 ==0){
                wait();
            }
            if(current>n) break;
            System.out.println("fizzbizz");
            current++;
            notifyAll();
        }
    }

    public synchronized  void number() throws InterruptedException {
        while (current<=n){
            while (current<=n && current %3==0 && current %5==0){
                wait();
            }
            System.out.println(current);
            if(current>n) break;
            current++;
            notifyAll();
        }

    }
    public static void main(String[] args) {

        int n = 15;
        JPint2 jPint2 = new JPint2(n);
        Thread t1 = new Thread(()->{
            try{
                jPint2.fizz();
            }
            catch (InterruptedException e){}
        });
        Thread t2 = new Thread(()->{
            try{
                jPint2.bizz();
            }
            catch (InterruptedException e){}
        });
        Thread t3 = new Thread(()->{
            try{
                jPint2.fizzBizz();
            }
            catch (InterruptedException e){}
        });
        Thread t4 = new Thread(()->{
            try{
                jPint2.number();
            }
            catch (InterruptedException e){}
        });
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }


}
