package interview;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class SourceDetils {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 7, 5}; // Example array
        int target = 13;
        int start = 0, sum = 0;

        for(int end=0;end<arr.length;end++){
            sum += arr[end];
            while (sum>target && start<end){
                sum-= arr[start];
                start++;
            }

            if(sum==target){
                for(int i=start;i<=end;i++){
                    System.out.print(arr[i] + " ");
                }
                return;
            }

        }

        System.out.println("No subarray found with sum " + target);
    }

}
