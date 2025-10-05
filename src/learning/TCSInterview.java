package learning;

import java.util.Arrays;
import java.util.Scanner;

public class TCSInterview {
    public static void main(String[] args) {
        System.out.println("please give input");
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        //String str1  = "listen";
        //String str2 = "silent";
        char[] arr1 = str1.toCharArray();
        char[] arr2 =str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        boolean flag = Arrays.equals(arr1,arr2);
        if(flag){
            System.out.println("its matching");
        }
        else {
            System.out.println("Its not matching");
        }
    }
}
