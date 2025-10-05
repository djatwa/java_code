package learning.java8practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindEvenOddNumber {
    public static void main(String[] args) {
        //List<String> list = Arrays.asList("dinesh","dinu","jatwa");
        List<Integer> list = Arrays.asList(10,20,40,70,90);
        //System.out.println(list.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList()));
        /*  //find even or odd number
        List<Integer> ans = list.stream().filter(i -> i % 2!= 0).collect(Collectors.toList());
        System.out.println(ans);*/
        //sort in descending order
        //System.out.println(list.stream().sorted(Comparator.reverseOrder()).toList());
        //multiply by 2
        //System.out.println(list.stream().map(i->i*2).toList());
        // sort string based on length
        //List<String> ans = s.chars().mapToObj(i->(char)i).collect(groupingBy(Function.identity()
        //                ,Collectors.counting())).entrySet().stream()
        //                .filter(i->i.getValue()==0).
        //                map(j->j.getKey())
        //List<String> ans = list.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
        //int ans = list.stream().sorted(Comparator.reverseOrder()).findFirst().get();
        //int ans = list.stream().max(Comparator.reverseOrder()).get();
         int ans = list.stream().min((a,b)->Integer.compare(a,b)).get();
        System.out.println("ans " + ans);
        String str = "dineshjatedwa";
        int num = 1234567;
        int[] digits = Integer.toString(num).chars().map(c -> c-'0').toArray();
        System.out.println(Arrays.toString(digits));
        char ch = str.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(j->j.getValue()==1).map(key->key.getKey()).findFirst().get();
        System.out.println(ch);
        System.out.println(Arrays.stream(digits).boxed().sorted(Comparator.reverseOrder()).findFirst().get());
    }

}
