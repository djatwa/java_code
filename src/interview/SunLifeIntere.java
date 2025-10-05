package interview;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SunLifeIntere {
    public static void main(String[] args) {
        String str="ddinedshdjatwa";
        int left=0;
        int max=0;
        Set<Character> set = new LinkedHashSet<>();
        for(int right=0;right<str.length();right++){
            if(set.contains(str.charAt(right))){
                set.remove(str.charAt(left++));
            }
            set.add(str.charAt(right));
            max = Math.max(max,right-left+1);

        }
        System.out.println(max);
        System.out.println(set);

    }
}
