package learning.binarysearch;
//find Search in rotated sorted array
public class SearchRoatedSortedArray {
    //case 1 :- find pivot its the same as to find pickIndex..find value int the array where next value is decending
    // case 2 find is start element >= to mid element -->end =mid-1;
    // case 3 if start element is <= mid element -->start = mid+1
    //case 4 if you not find element that return 1
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(binaySearch(arr,target));
      }

    static int binaySearch(int[] arr,int target){
        int pivot = fibdPivot(arr);
        //if pivot is not returing any thing its means array is not rotated
        // than do normal binary search
        if(pivot == -1){
            return binarySearch(arr,target,0,arr.length-1);
        }
        //if you founf pivot its mean you have two sorted array
        //case 1
        if(pivot==target){
            return pivot;
        }
        //case 2if target is grater that start
        // its means checkinh in first array
        if(target>=arr[0]){
            return binarySearch(arr,target,0,pivot-1);
        }
        // checking in secong array
        //case 3 if target is less that start

            return binarySearch(arr,target,pivot+1,arr.length-1);
    }

    private static int binarySearch(int[] arr, int target, int start, int end) {
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target>arr[mid]){
                start = mid+1;
            } else if (target<arr[mid]) {
                end = mid-1;
            }
            else return mid;
        }
        return -1;

    }

    private static int fibdPivot(int[] arr) {
     int start=0;
     int end = arr.length-1;
     while (start<=end){
         int mid = start+(end-start)/2;
         if(mid < end && arr[mid]>arr[mid+1]){
             return mid;
         }  if (mid > start && arr[mid]<arr[mid-1]) {
             return mid-1;
         }
         // ignoring all element which are small from mid
         if(arr[mid]<=start){
             end = mid-1;
         }else {
             start = mid+1;
         }
     }
     return -1;
    }
}
