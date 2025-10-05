package learning;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TCSOnterview2 {
    public static void main(String[] args) {
        //String[] arr = {"cat","eat","tac","tae","ate"};
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] arr  = Arrays.stream(str.split(",")).map(String::trim).toArray(String[]::new);
        Map<String, List<String>> ans = Arrays.stream(arr).collect(Collectors.groupingBy(TCSOnterview2::getNamgram));
        System.out.println(ans);
        }

    private static String getNamgram(String str) {
        char[] ch = str.toCharArray();
        Arrays.sort(ch);
        return new String(ch);
    }
}
