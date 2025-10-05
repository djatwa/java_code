package learning.intervews;

import java.util.*;

public class TestStr {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int n = arr.length;
        int[] res = new int[n];
        res[0] = 1;
        for(int i=1;i< arr.length;i++){
            res[i] = res[i-1]*arr[i-1];
        }
        int suffix=1;
        for(int i= arr.length-1;i>=0;i--){
            res[i] *= suffix;
            suffix *= arr[i];
        }
        System.out.println(Arrays.toString(res));
    }
}
