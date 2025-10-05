package learning.dsaPractice;

import java.util.Arrays;

public class LongestPreffix {
    public static void main(String[] args) {
        String[] str = {"flower","flow","flight"};
        System.out.println(getPreffix(str));

    }

    private static String getPreffix(String[] str) {

        Arrays.sort(str);
        String strFirst = str[0];
        String strLast = str[str.length-1];
        int index=0;
        while (index<strFirst.length()){
            if(strFirst.charAt(index)==strLast.charAt(index)){
                index++;
            }
            else break;
        }
        return index==0?"":strFirst.substring(0,index);
    }
}
