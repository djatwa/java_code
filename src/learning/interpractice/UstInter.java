package learning.interpractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UstInter {
    public static void main(String[] args) {
        //List<Integer> list = List.of(1,2,3,4,5,6,7,8);
        Integer a[] = {-6,-4,2,4,9,-6,4,8,-6};
        List<Integer> sorrtedList = Arrays.stream(a).distinct().
        sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sorrtedList);
       // System.out.println(null);

    }
}
