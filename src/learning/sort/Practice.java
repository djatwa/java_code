package learning.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Practice {
    public static void main(String[] args) {
        int[] arr = {4,5,1,2,3};
        insertionSorts(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static int[] insertionSorts(int[] arr) {
        //int i=0;
       for(int i=0;i<arr.length-1;i++){
           for(int j=i+1;j>0;j--){
               if(arr[j]<arr[j-1]){
                 int temp = arr[j];
                 arr[j] = arr[j-1];
                 arr[j-1] = temp;
               }
               else break;
           }
       }
       return arr;
    }
}

