package learning.dsaPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSum {
    public static void main(String[] args) {
        int[] nums = {10, 2, 3, 4, 5, 7, 8};
        int target = 23;
        Arrays.sort(nums);
        System.out.println(find4Sum(nums,target));
    }

    private static List<List<Integer>> find4Sum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<List<Integer>>();
       for(int i=0;i<nums.length;i++){
           if(i>0 && nums[i]==nums[i-1]) continue;
           for (int j=i+1;j<nums.length;){
               int p = j+1;
               int q = nums.length-1;
               while (p<q){
                   long sum = (long) nums[i]+ (long)nums[j]+ (long)nums[p]+ (long) nums[q];
                   if(sum<target){
                       p++;
                   } else if (sum>target) {
                       q--;
                   }
                   else{
                       List<Integer> list = new ArrayList<>();
                       list.add(nums[i]);
                       list.add(nums[j]);
                       list.add(nums[p]);
                       list.add(nums[q]);
                       result.add(list);
                       p++;
                       q--;
                       while (p<q && nums[p]==nums[p-1]){
                           p++;
                       }
                   }
               }
               j++;
               while(j<nums.length && nums[j]==nums[j-1]){
                   j++;
               }
           }
       }
        return result;
    }
}
