package learning.sort;

public class FindSmallestMissingNum {
    public static void main(String[] args) {
        int[] arr = {-1,1,3,4};
        System.out.println(findMissingNumber(arr));
    }
    private static int findMissingNumber(int[] arr) {
        int i=0;
        while (i<arr.length){
            int correctIndex = arr[i]-1;
            if(arr[i]>0 && arr[i]< arr.length && arr[i]!= arr[correctIndex] ){
                swapCorrectIndex(arr,i,correctIndex);
            }
            i++;
        }
        for (int index = 0;index<arr.length;index++){
            if(arr[index] != index+1){
                return index+1;
            }
        }
        return arr.length+1;
    }

    private static void swapCorrectIndex(int[] arr, int i, int correctIndex) {
        int temp = arr[i];
        arr[i] = arr[correctIndex];
        arr[correctIndex] = temp;
    }
}
