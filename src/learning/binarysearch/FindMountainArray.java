package learning.binarysearch;
// find pick and check Aessending and Descending both array target
public class FindMountainArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,3,1};
        int target = 3;
        System.out.println(findMountainArray(arr,target));
    }

    public static int findMountainArray(int[] arr,int target){
        int pick = findPickElement(arr);
        int firstArray = binarySearch(arr,target,0,pick);
        //we checked in first array
        if(firstArray != -1){
            return firstArray;
        }
        // we are checking in second array where the value are getting change
        return binarySearch(arr,target,pick+1,arr.length-1);

    }
    private static int findPickElement(int[] arr) {
        int start =0;
        int end = arr.length-1;
        while (start<end){
            int mid = start+ (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end = mid;
            }
            else if(arr[mid]<arr[mid+1]){
                start = mid+1;
            }
        }
        return start;
    }
    static int binarySearch(int[] arr,int target,int start,int end){
        boolean isAsc = arr[start] <arr[end];
        while (start<=end){
            int mid = start +(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(isAsc){
                if(target>arr[mid]){
                    start = mid+1;
                }
                else {
                    end = mid-1;
                }
            }
            else {
                // just do same as decending binary search
                if(target<arr[mid]){
                    start = mid+1;
                }
                else {
                    end = mid-1;
                }
            }
        }
        return -1;
    }
}
