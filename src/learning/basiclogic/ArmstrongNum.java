package learning.basiclogic;
//print 3 digit arm strong number
public class ArmstrongNum {
    public static void main(String[] args) {
        //int a =153;
        //boolean armnum = armestroeng(a);
        for(int i=100;i<=1000;i++){
            if(armestroeng(i)){
                System.out.println(i);
            }
        }
    }

    private static boolean armestroeng(int b) {
        int a =b;
        int sum =0;
        while(a>0){
          int rem = a%10;
          int cube = rem*rem*rem;
          sum += cube;
          a= a/10;
        }
        if(sum ==b){
            return true;
        }
        return false;
    }
}
