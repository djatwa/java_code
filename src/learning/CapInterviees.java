package learning;

import java.util.stream.IntStream;

public class CapInterviees {
    public static void main(String[] args) {
        IntStream.rangeClosed(1,100).filter(CapInterviees::isPerfact).forEach(n->
                System.out.println(n + " is perfact number")
        );
    }
    public static boolean isPerfact(int number){
        int sumNumber = IntStream.rangeClosed(1,number/2).filter(i->number%i==0).sum();
        return sumNumber==number;
    }
}
