package learning.sort;
// select element and put in correct index example find largest element in the array and put in last index
// same as second largest element and put in 2nd largest index
// time complexicity for both worst and best case is O(N^2)


import java.util.Arrays;

public class Selection {
    public static void main(String[] args) {
        int[] arr = {4,-5,-1,2,3};
        findSelectionArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void findSelectionArray(int[] arr) {
        for (int i=0;i<arr.length;i++){
            int last = arr.length-i-1;
            int maxIndex = getMaxIndexs(arr,0,last);
            swapArray(arr,maxIndex,last);
        }
    }

    private static int getMaxIndexs(int[] arr, int start, int last) {
        int max = start;
        for (int i=start;i<last;i++){
            if(arr[max]<arr[i]){
                max =i;
            }
        }
        return max;
    }
    static void swapArray(int[] arr,int first,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
