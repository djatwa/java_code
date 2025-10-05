package learning.intervews;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Ltts {
    public static void main(String[] args) {
        int[] nums1 = {0, 1,1, 0, 3, 12};
        move(nums1);
        System.out.println(Arrays.toString(nums1)); // Output: [1, 3, 12, 0, 0]

        int[] nums2 = {0, 0, 1};
        move(nums2);
        System.out.println(Arrays.toString(nums2)); // Output: [1, 0, 0]

        int[] nums3 = {1, 2, 3, 4};
        move(nums3);
        System.out.println(Arrays.toString(nums3)); // Output: [1, 2, 3, 4]

        int[] nums4 = {0, 0, 0, 1};
        move(nums4);
        System.out.println(Arrays.toString(nums4)); // Output: [1, 0, 0, 0]

        int[] nums5 = {0};
        move(nums5);
        System.out.println(Arrays.toString(nums5)); // Output: [0]

    }
    public static void move(int[] nums) {
        int j=0;
        int temp=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){//{0, 1, 0, 3, 12};
             // if(i!=temp) {
                  int temp1 = nums[i];
                  nums[i] = nums[temp];
                  nums[temp] = temp1;
             // }
              temp++;
            }
        }
        // Your Implementation here
//        int index = 0;
//        for(int val:nums){//{0, 1, 0, 3, 12};
//            if(val!=0){
//                nums[index++] = val;
//            }
//        }
//        while (index<nums.length){
//            nums[index++] = 0;
//        }
    }
}
