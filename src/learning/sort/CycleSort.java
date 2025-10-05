package learning.sort;

import java.util.Arrays;

///Important (find missing number from unsorted array ///or find smallest posstive number/// or find duplicat number)
// Question contain when given number from rang 1-N
// space complexity i so(n) time complexity is 0(1)
public class CycleSort {
    public static void main(String[] args) {
        int[] arr = {3,5,1,2,4};
        findIndexs1(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void findIndexs1(int[] arr) {
      int i=0;
      while (i<arr.length){
          // iska matlab 3 -> 0 index per hai actal mai usko 2 index per hona chaiye matlab 3-1=2
          int correctIndex = arr[i]-1;
          if(arr[i] != arr[correctIndex]){
              swapNumbers(arr,i,correctIndex);
          }
          else {
              i++;
          }
      }
    }

    private static void swapNumbers(int[] arr, int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

    }
}
