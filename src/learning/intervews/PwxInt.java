package learning.intervews;

public class PwxInt {
    static boolean oddNumber = true;
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            for(int i=0;i<10;i++){
                while (!oddNumber){

                }
                System.out.println("odd");
                oddNumber = false;
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=0;i<10;i++){
                while (oddNumber){

                }
                System.out.println("even");
                oddNumber = false;
                //System.out.println("even");
               // oddNumber = false;
            }
        });
        t1.start();
        t2.start();
    }

}

