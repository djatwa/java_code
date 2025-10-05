package learning.basiclogic;
///how many time 7 repeat in the number
public class NumberOccurance {
    public static void main(String[] args) {
        long n = 13475679757l;
        int count =0;
       while(n>0) {
           long rem = n%10;
           if(rem==7){
               count ++;

           }
           n = n/10;
       }
        System.out.println(count);
    }
}
