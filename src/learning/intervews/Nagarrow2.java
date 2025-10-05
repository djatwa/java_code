package learning.intervews;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Nagarrow2 {
    public static void main(String[] args) {
        int[] arr = {0,2,1,2,0,1,0,0,2};
        int low=0,mid =0,high =arr.length-1;
        while (mid<=high){
            switch (arr[mid]){
                case 0:
                    int temp  = arr[low];
                    arr[low] = arr[mid];
                    arr[mid] = temp;
                    low++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    int temp2 = arr[mid];
                    arr[mid] = arr[high];
                    arr[high] = temp2;
                    high--;
                    break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
