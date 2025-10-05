package learning.interpractice;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s1 = "ARADHYA";
        String s2 = "HARDAYA";
        char y[] = s1.toCharArray();
        char a[]  =s2.toCharArray();
        Arrays.sort(y);
        Arrays.sort(a);
        Boolean flag = Arrays.equals(a,y);
        if(flag){
            System.out.println("its Anagram");
        }
        else System.out.println("its not anagram");
    }

}
