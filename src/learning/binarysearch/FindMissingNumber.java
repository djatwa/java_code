package learning.binarysearch;

import java.util.Arrays;

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = {5,3,2,1};
        int n = arr.length+1;
        int exp = n*(n+1)/2;
       int totalnum = Arrays.stream(arr).sum();
        System.out.println(exp-totalnum);
    }
}
