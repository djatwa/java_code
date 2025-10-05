package interview;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

public class HealthEdeg {
    public static void main(String[] args) {
        String str = "abcabcdbb";
       Set<Character> set = new HashSet<>();
       int left=0;
       int max = 0;
       int right=0;
       while(right<str.length()){
           char ch = str.charAt(right);
           if(!set.contains(ch)){
               set.add(ch);
               right++;
           }
           else {
               set.remove(ch);
               left++;
           }
       }
        System.out.println(set);
        System.out.println(set.size());

    }
}
