package learning.interpractice;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PapayaInter {
    public static void main(String[] args) {
        String str1= "abba";
        String str2 = "baab";
        if(str1.length() != str2.length()){
            System.out.println("its not anagram");
        }
        Map<Integer, Long> charCount1 =  str1.chars().boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Boolean flag = charCount1.equals(str2.chars().boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
        if(flag){
            System.out.println("its anagram");
        }
        else System.out.println("its not anagram");
    }
        /*char[] strArray1 =str1.toCharArray();
        char[] strArray2 = str2.toCharArray();
        Arrays.sort(strArray1);
        Arrays.sort(strArray2);
        Boolean flag = Arrays.equals(strArray1,strArray2);
        if(flag){
            System.out.println("its anagram");
        }
        else System.out.println("its not anagram");
    }*/
}
