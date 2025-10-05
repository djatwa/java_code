package learning.interpractice;

import java.util.Arrays;
import java.util.Comparator;

public class IBMInte {
    public static void main(String[] args) {
        int num[] = {10,30,50,20,60};
        int maxElement = Arrays.stream(num).max().orElseThrow(IllegalAccessError::new);
        System.out.println(maxElement);
        //int secondhighElement = Arrays.stream(num).boxed().sorted((a,b)-> b-a).skip(1).findFirst()
        //        .orElseThrow(()-> new IllegalArgumentException("Array Should not be empty"));
        //second highiest number
        //Arrays.stream(num).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        Integer result = Arrays.stream(num).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(result);
    }
}
