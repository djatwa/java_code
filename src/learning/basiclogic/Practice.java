package learning.basiclogic;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

///its checking 5th index value or based on a value
// 0,1,1,2,3,5,8,13
public class Practice {
    public static void main(String[] args) {
        int[] arr = {5, 7, 7, 7, 7, 8, 8, 10};
        int target = 7;
        System.out.println(Arrays.toString(binarySearchs(arr,target)));
    }

    private static int[] binarySearchs(int[] arr, int target) {
       int[] ans = {-1,-1};
       int start = getIndesxValue(arr,target,true);
        int end = getIndesxValue(arr,target,false);
        ans[0] = start;
        ans[1] = end;
        return ans;
    }

    private static int getIndesxValue(int[] arr, int target, boolean b) {
        int ans=-1;
        int start=0;
        int end = arr.length-1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target>arr[mid]){
                start = mid+1;
            }
            else if(target<arr[mid]){
                end = mid-1;
            }
            else {
                ans=mid;
                if(b){
                    end = mid-1;
                }
                else {
                    start = mid+1;
                }
            }
        }
        return ans;
    }
}

