package learning.basiclogic;

public class PrimeNum {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        int num = 97;
        boolean flag = isPrime(num);
        if(flag){
            System.out.println("its prime number");
        }
        else System.out.println("its not prime number");

    }

    public static boolean isPrime(int num) {

        int c=2;
        while(c*c <num){
            if(num %c==0){
                return false;
            }
            c += 1;
        }
        return true;
    }

}
