package learning.dsaPractice;

import java.util.Arrays;

public class SumToNum {
    public static void main(String[] args) {
        int[] nums = {2,5,5,11};
        int target = 7;
        System.out.println(Arrays.toString(findToSumNum(nums,target)));

    }

    private static int[] findToSumNum(int[] nums, int target) {

        for(int i=0;i<nums.length;i++) {
            //every time we need to start j from next elemnt in the array
            for (int j = i+1; j < nums.length; j++) {
                    int sum = nums[i] + nums[j];
                    if (sum == target) {
                        return new int[]{i, j};
                    }
            }
        }
        return new int[] {-1,-1};
    }
}
