package interview;

import java.util.HashSet;
import java.util.Set;

public class J2W {
    public static void main(String[] args) {
        String s = "bbedcdbbbcde";
        int left=0,right =0,maxLength=0;
        Set<Character> set = new HashSet<>();
        while (right<s.length()){
            char c = s.charAt(right);
            if(!set.contains(c)){
                set.add(c);
                right++;
                maxLength = Math.max(maxLength,set.size());
            }
            else {
                set.remove(c);
                left++;
            }
        }
        System.out.println(set);
        System.out.println(maxLength);
    }
}


