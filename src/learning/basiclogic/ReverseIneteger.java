package learning.basiclogic;

public class ReverseIneteger {
    public static void main(String[] args) {
        long n = 134756l;
        int count =0;
        long temp=0;
        long rem = 0;
        while(n>0) {
            rem = n%10;
            temp = rem+temp*10;
            n = n/10;
        }
        System.out.println(temp);
    }
}
