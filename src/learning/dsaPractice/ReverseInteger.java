package learning.dsaPractice;
//LeetCode 7
public class ReverseInteger {
    public static void main(String[] args) {
        int x = 123;
        int sum = x;
        int temp=0;
        //int sum=0;
        while (sum!=0){
            int rem = sum%10;
            //over flow condition
            if(temp>Integer.MAX_VALUE/10 || temp<Integer.MIN_VALUE/10){
                System.out.println(0);
                break;
            }
            temp = temp*10+rem;//3+32+
            sum = sum/10;
        }
        //int result = (int) temp;
        System.out.println(temp);
    }
}
