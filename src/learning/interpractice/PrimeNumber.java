package learning.interpractice;

import java.util.stream.IntStream;

public class PrimeNumber {
    public static void main(String[] args) {
     int a =12;
        boolean b = a>1 && IntStream.range(2,a).noneMatch(num->a%num==0);
        if(b){
            System.out.println("its prime number");
        }
        else {
            System.out.println("not prime number");
        }

    }

}
