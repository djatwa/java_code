package learning.intervews;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Practicejava8 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 56, 78, 23, 10, 24, 50, 11);
        List<Integer> list1 = Arrays.asList(7, 55, 19);
        System.out.println(list.stream().map(i->i*3).filter(j->j>50).collect(Collectors.toList()));
        System.out.println(Stream.concat(list.stream(),list1.stream()).toList());
        //System.out.println(list.stream().min(Integer::compare).get());
        //String str = "Java article are awesome";
        //str = str.replaceAll(" ","");
        //char[] ch = str.toCharArray();
        /*System.out.println(str.chars().mapToObj(i->(char)i).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(j->j.getValue()>1).map(Map.Entry::getKey).findFirst().get());
*/
        //System.out.println(list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));
       /* long c = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()>1).count();
        if(c>1){
            System.out.println(true);
        }
        else System.out.println(false);*/
       /* System.out.println(LocalDate.now());
        System.out.println(LocalTime.now());
        System.out.println(LocalDateTime.now());*/
    }
}
