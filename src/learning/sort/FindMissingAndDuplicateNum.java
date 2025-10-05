package learning.sort;

import java.util.ArrayList;
import java.util.List;

public class FindMissingAndDuplicateNum {
    public static void main(String[] args) {
        int arr[] = {1,2,2,4};
        System.out.println(findMissingNumber(arr));
    }
    private static List<Integer> findMissingNumber(int[] arr) {
        int i=0;
        while (i<arr.length){
            int correctIndex = arr[i]-1;
            if(arr[i]!= arr[correctIndex] ){
                swapCorrectIndex(arr,i,correctIndex);
            }
            i++;
        }
        List<Integer> list = new ArrayList<>();
        for (int index = 0;index<arr.length;index++){
            if(arr[index] != index+1){
                list.add(index+1);
                list.add(arr[index]);
            }
        }
        return list;
    }

    private static void swapCorrectIndex(int[] arr, int i, int correctIndex) {
        int temp = arr[i];
        arr[i] = arr[correctIndex];
        arr[correctIndex] = temp;
    }
}
