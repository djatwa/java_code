package learning.binarysearch;

public class FllorNumber {
    public static void main(String[] args) {
        // int[] arr = {2,4,6,8,9,10}
        // example taget =4 than CeilingNum for this is 4
        // if target =5 than CeilingNum for this is 4(this target number is not there in array but first
        // smaller number is 4)
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 15;
        System.out.println(findCelling(arr, target));
    }

    private static int findCelling(int[] arr, int target) {
        if (target > arr[arr.length-1]) {
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target > arr[mid]) {
                start = mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            }
        }
        return end;
    }
}
