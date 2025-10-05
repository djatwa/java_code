package learning.interpractice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RepeatingChar {
    public static void main(String[] args) {
        String s= "diinesshh";
        char y[] = s.toCharArray();
        int size = s.length();
        System.out.println(s.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList()));





        Map<Character,Integer> map = new HashMap<>();
        int i =0;
        while (i!=size){
            if(map.containsKey(y[i])==false){
                map.put(y[i],1);

            }
            else {
                int oldval = map.get(y[i]);
                int newval = oldval+1;
                map.put(y[i],newval);
            }
            ++i;
        }
        System.out.println(map);
        Set<Map.Entry<Character, Integer>> newmap = map.entrySet();
        for( Map.Entry<Character,Integer> data : newmap){
            System.out.print(data.getKey());
            System.out.println(data.getValue());
        }
       List<Character> str3 = s.chars().mapToObj(a->(char)a).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
               .entrySet().stream().filter(r->r.getValue()>1)
               .map(e->e.getKey()).collect(Collectors.toList());
        System.out.println(str3);
    }
}
