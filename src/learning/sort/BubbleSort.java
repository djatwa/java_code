package learning.sort;

import java.util.Arrays;

// find serch based on bubble serch
// check each element and swap
//the bubble sort also known as  sinking and exchange sort
// best case O(N)
// worst case O(N^2)
// if the size of array is growing the no of comperession also growing
// when j never swap its mean array sorted hence we can end the program(Best case (N-1))
// when we get Decending order array
//stable array--: when original order  maintain as per the array
// unable stable  when original not order  maintain as per the array
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr =  {1,7,0,6,0,2};
        compareSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void compareSort(int[] arr) {
        // run the step n-1 times
        boolean swapped = false;
        for (int i=0;i<arr.length;i++){
            for (int j=1;j<arr.length-i;j++){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }

    }
}
