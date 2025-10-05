package learning.binarysearch;
//Peack index in a Mountain array/biotonic array
public class PickIndexMountainArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,3,1};
        System.out.println(mountainArray(arr));
    }

    private static int mountainArray(int[] arr) {
        int start=0;
        int end=arr.length;
        while (start< end){
            int mid = start + (end-start)/2;
            if(arr[mid]<arr[mid+1]){
                start =  mid+1;
            }
            else if(arr[mid]>arr[mid+1]){
                end = mid;
            }
        }
        return start;
    }
}
