package learning.sort;

import java.util.ArrayList;
import java.util.List;

public class FindMultipalDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};
        System.out.println(findDupilcate(arr));
    }
    private static List<Integer> findDupilcate(int[] arr) {
        int i=0;
        while (i<arr.length){
            int correctIndex = arr[i]-1;
            if(arr[i]!= arr[correctIndex] ){
                swapCorrectIndex(arr,i,correctIndex);
            }
            else {
                i++;
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int index = 0;index<arr.length;index++){
            if(arr[index] != index+1){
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
