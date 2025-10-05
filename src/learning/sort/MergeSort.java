package learning.sort;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {3,4,2,5,1,6};
        arr = mergeSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static int[] mergeSort(int[] arr){
        if(arr.length==1){
            return arr;
        }
        int midSize= arr.length/2;
        //mid se left wala
        int[] left = mergeSort(Arrays.copyOfRange(arr,0,midSize));
        //mid se right wala
        int[] right = mergeSort(Arrays.copyOfRange(arr,midSize,arr.length));
        return merge(left,right);
    }

    private static int[] merge(int[] left, int[] right) {
        int mix[]  = new int[left.length+right.length];
        int i=0;
        int j=0;
        int k=0;
        while (i<left.length && j<right.length){
            if(left[i]<right[j]){
                mix[k] =left[i];
                i++;
            }
            else {
                mix[k] = right[j];
                j++;
            }
            k++;
        }
        //it may be possible one of the array is not complete
        // add remaining elemnt in the array
        // int[] left = {1,2,4,5,9,13} and int his case lest array lenght is more so those
        // elemnt will add in the mis []
        // int [] right = {2,,8,3}
        while (i<left.length){
            mix[k]= left[i];
            i++;
            k++;
        }
        while(j<right.length){
            mix[k]= right[j];
            j++;
            k++;
        }
        return mix;
    }
}
