package learning.binarysearch;
//order ognastic Binary search
public class OrderOrgansticSearch {
    public static void main(String[] args) {
        //int[] arr = {-18,-12,-4,0,2,3,4,15,16,18,22,45,89};
        int[] arr = {99,88,75,22,11,10,0,5,2,-3,-2};
        int target = 22;
        System.out.println(ognastic(arr,target));
    }

    private static int ognastic(int[] arr,int target) {
        int start =0;
        int end  =arr.length-1;
        boolean isAsc = arr[start] <arr[end];
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]== target){
                return mid;
            }
            if(isAsc) {
                if (target > arr[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
            else {
                if (target < arr[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}
