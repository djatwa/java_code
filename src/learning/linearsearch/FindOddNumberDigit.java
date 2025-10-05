package learning.linearsearch;

import java.util.Arrays;
import java.util.stream.Collectors;

public class FindOddNumberDigit {
    public static void main(String[] args) {
        int[] arr = {12,245,2,6,7896,123,1334567};
        Arrays.stream(arr)
                .filter(n -> n % 2 == 0)
                .boxed()
                .collect(Collectors.toList());
        System.out.println(findOddNumber(arr));
        System.out.println(oddNumber(-1334567));
    }

    private static int findOddNumber(int[] arr) {
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(odd(arr[i])){
                count++;
            }
        }
        return count;
    }

    private static boolean odd(int o) {
        int numOfDidgit = oddNumber(o);
        return numOfDidgit%2!=0;
    }

    private static int oddNumber(int n) {
        if(n<0){
            n = n *-1;
        }
        int count =0;
        while(n>0){
            count++;
            n  =n/10;
        }
        //odd(count);
        return count;
    }
}
