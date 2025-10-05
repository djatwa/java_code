package learning.sort;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {4,-5,-1,2,3};
        //sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void sort(int[] arr, int low,int high) {
        // checking if array is already sorted or not
        if(low>=high){
            return;
        }
        int s= low;
        int e = high;
        int mid = s+(e-s)/2;
        int pivot = arr[mid];
        while (s<=e){
            //ager srart < end se start pointer to ++ ker do
            while (arr[s]<arr[e]){
                s++;
            }//agger end > pivot se to e -- ker do
            while (arr[e]>pivot){
                e--;
            }
            // is above condition mai s and i ki value cahnge ho saklti hai islye again smae condition
            if(s<=e){
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e]= temp;
                s++;
                e--;
            }
        }
        //recession pivot ke lest wake park ka and right wale part ka
        sort(arr,low,e);
        sort(arr,s,high);
    }
}
