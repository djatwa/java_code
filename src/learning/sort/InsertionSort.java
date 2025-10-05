package learning.sort;

import java.util.Arrays;
/// time complexity O(N^2)
public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {4,5,1,2,3};
        insertionSorts(arr);
        System.out.println(Arrays.toString(arr));

    }

    private static void insertionSorts(int[] arr) {
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    swapNumber(arr,j,j-1);
                }
                else {
                    break;
                }
            }
        }
    }

    private static void swapNumber(int[] arr, int j, int i) {
        int temp = arr[j];
        arr[j] = arr[j-1];
        arr[j-1] =temp;
    }
}
