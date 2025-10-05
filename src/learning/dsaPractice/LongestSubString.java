package learning.dsaPractice;

import java.util.HashSet;
import java.util.Set;
//Leet Code 3
public class LongestSubString {
    public static void main(String[] args) {
        String str = "abcabcbb";
        Set<Character> set = new HashSet<>();
        int left=0,right=0;
        int max = 0;
        while(right<str.length()){
            char ch = str.charAt(right);
            if(set.contains(ch)){
                // elemen remove from starting
                //ye end point hai jo ki start hota hai 0 index or tabhi age badta hai jub
                // char already exsist in the set
                set.remove(str.charAt(left));
                left++;
            }
            else {
                //agar set mai ch nhi hai to usko add ker dega or pointer move ho jayga new char par
                set.add(ch);
                // find max value
                max= Math.max(max,right-left+1);
                right++;
            }

        }
        System.out.println(max);
    }
}
