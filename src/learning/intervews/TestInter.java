package learning.intervews;

import java.util.*;
import java.util.stream.Collectors;

public class TestInter {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,8,9);
        List<String> listStr = List.of("one","two", "three");
        System.out.println(listStr.stream().map(String::toUpperCase).collect(Collectors.joining("")));
        System.out.println(list.stream().mapToInt(Integer::intValue).sum());
        String[] strArray = { "array", "apple", "rat"};
        Map<Character,Integer> map = new LinkedHashMap<>();
        for(int i=0;i<strArray.length;i++){
            char[] ch = strArray[i].toCharArray();
            for(char c:ch) {
                map.put(c,map.getOrDefault(c,0)+1);
                /*if (!map.containsKey(ch[j])) {
                    map.put(ch[j], 1);
                } else {
                    map.put(ch[j], map.get(ch[j]) + 1);
                }*/
            }
            System.out.println(map);
            System.out.println(map.entrySet().stream().filter(k->k.getValue()==1).map(Map.Entry::getKey).collect(Collectors.toList()));
            /*for(char c :ch){
                if(map.get(c)==1){
                    System.out.println(c);
                }
            }*/

        }
       /* System.out.println(map);
        map.entrySet().stream().filter(i->i.getValue()==1).map(Map.Entry::getKey).*/
       /* Input: array
        First non-repeated character: y

        Input: apple
        First non-repeated character: a

        Input: rat
        First non-repeated character: r
*/
    }
}
