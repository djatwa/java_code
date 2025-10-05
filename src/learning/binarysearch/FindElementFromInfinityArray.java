package learning.binarysearch;
//find possition of an element in a storted array of infinite numbers
public class FindElementFromInfinityArray {
    public static void main(String[] args) {
        int[] arr  = {3,5,7,9,10,90,100,130,140,160,170};
        int target = 10;
        System.out.println(ans(arr,target));
    }

    public static int ans(int[] arr,int target){
        int start=0;
        int end =1;
        while(target>arr[end]){
          int newStart = end+1;
          end = end+(end-start+1)*2;
          start = newStart;
        }
        return findInfinityNumber(arr,target,start,end);
    }

    private static int findInfinityNumber(int[] arr, int target, int start, int end) {
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target>arr[mid]){
                start = mid+1;
            } else if (target<arr[mid]) {
                end = mid-1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }

}
