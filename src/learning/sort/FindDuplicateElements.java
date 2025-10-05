package learning.sort;

import java.util.ArrayList;
import java.util.List;

public class FindDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1,3,4,2,2,3};
        System.out.println(findDupilcate(arr));
    }

    private static List<Integer> findDupilcate(int[] arr) {
        int i=0;
        List<Integer> list = new ArrayList<>();
        while (i< arr.length){
            if(arr[i] != i+1) {
                int coresctIndex = arr[i] - 1;
                if (arr[i] != arr[coresctIndex]) {
                    swapCorrectIndex(arr, i, coresctIndex);
                }
                else {
                    list.add(arr[i]);
                    i++;
                    //return list;
                    //return list;
                    //return list;
                }
            }
            else i++;
        }
        return list;
    }

    private static void swapCorrectIndex(int[] arr, int i, int correctIndex) {
        int temp = arr[i];
        arr[i] = arr[correctIndex];
        arr[correctIndex] = temp;
    }
}
