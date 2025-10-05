package learning.interpractice;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Map.Entry.comparingByValue;
import static java.util.stream.Collectors.groupingBy;

public class NonRepetingChar {
    public static void main(String[] args) {
        String s = "spiderrmaann";
        //char[] sh = s.toCharArray();
        Map<Character, Long> result = s.chars().mapToObj(i->(char)i).collect(groupingBy(Function.identity()
                ,Collectors.counting()));//.entrySet().stream()
                //.filter(i->i.getValue()==1).
               // map(j->j.getKey()).collect(Collectors.toList());
        System.out.println(result);
        //Arrays.stream(sh)

        //System.out.println(str4);













        Character c= s.chars()
                .mapToObj(x -> (char) x)                  // box to Character
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap :: new,Collectors.counting())) // collect to Map<Character, Long>*/
                .entrySet().stream()
                .filter(entry -> entry.getValue()>1)
                .map(entry->entry.getKey())
                .findFirst().get();
                                   // or throw if source string is empty.getKey();
        System.out.println(c);
        //String s2 = s.chars().mapToObj(k->(char) k).collect(groupingBy(Function.identity(), counting()))
               // .entrySet().stream()
              //  .filter(l->l.getValue()==1).map(o->o.getKey()).collect(Collectors.joining(" "));
        //System.out.println(s2);
    }

}
