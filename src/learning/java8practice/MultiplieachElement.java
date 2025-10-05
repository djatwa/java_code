package learning.java8practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MultiplieachElement {
    public static void main(String[] args) {
        Integer[] arr = {1,2,3,4,5};
        List<Integer> list = Arrays.asList(arr);
        System.out.println(list.stream().map(i->i*2).collect(Collectors.toList()));
    }
}
