package learning.sort;

/// find missing value in the array
// hence you can see that is sorted version element == index
public class FindMissingOneElementNumber {
    public static void main(String[] args) {
        int[] arr = {4,0,2,1};
        int missing = findMissingNumber(arr);
        System.out.println(missing);
    }
    private static int findMissingNumber(int[] arr) {
      int i=0;
      while (i<arr.length){
          int correctIndex = arr[i];
          if(arr[i]< arr.length && arr[i]!= arr[correctIndex] ){
              swapCorrectIndex(arr,i,correctIndex);
          }
          i++;
      }
      for (int index = 0;index<arr.length;index++){
          if(arr[index] != index){
              return index;
          }
      }
      return arr.length;
    }

    private static void swapCorrectIndex(int[] arr, int i, int correctIndex) {
        int temp = arr[i];
        arr[i] = arr[correctIndex];
        arr[correctIndex] = temp;
    }
}
