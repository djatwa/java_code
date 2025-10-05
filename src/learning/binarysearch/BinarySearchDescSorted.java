package learning.binarysearch;

public class BinarySearchDescSorted {
    public static void main(String[] args) {
        int[] arr = {99,88,75,22,11,10,0,5,2,-3,-2};
        int target = -3;
        System.out.println(returnIndex(arr,target));
    }

    private static int returnIndex(int[] arr,int target) {
        int start =0;
        int end  =arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(target<arr[mid]){
                start = mid+1;
            }
            else if(target>arr[mid]){
                end = mid-1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }
}
