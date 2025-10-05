package learning.intervews;

import java.util.ArrayList;
import java.util.List;

public class Nagarrow {
    public static void main(String[] args) {
        int[] arr = {2,3,7,1,4,6,5,7,5};
        int i=0;
        while (i<arr.length){
            int correctIndex = arr[i]-1;
            if(arr[i]!=arr[correctIndex]){
                int temp = arr[correctIndex];
                arr[correctIndex] = arr[i];
                arr[i] = temp;
            }
            else {
                i++;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int index=0;index<arr.length;index++){
            if(arr[index] != index+1){
                list.add(arr[index]);
            }
        }
        System.out.println(list);
    }
}
