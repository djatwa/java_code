package learning.recussion;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,4,7,75,88,99};
        int target = 88;
        System.out.println(searchs1(arr,target,0,arr.length-1));
    }

    private static int searchs1(int[] arr, int target,int start,int end) {
        if(start >end){
            return -1;
        }
        int mid = start+(end-start)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(arr[mid]> target){
            return searchs1(arr,target,mid-1,start);
        }
        else {
            return searchs1(arr,target,mid+1,end);
        }
    }
}
