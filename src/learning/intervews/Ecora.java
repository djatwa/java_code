package learning.intervews;

import java.util.*;

//First Question
public class Ecora {
    public static void main(String[] args) {
        int[] arr = {5, 1, 3, 4, 7};
        int target = 12;
        System.out.println(binarySerch(arr,target));
    }

    private static int binarySerch(int[] arr, int target) {
        List<Integer> list = new ArrayList<>();
        int count = 0;
        Arrays.sort(arr);
        for(int i=0;i<arr.length-2;i++) {
            // if(i>0 && arr[i] != arr[i-1]) continue;
            int left = i + 1, right = arr.length - 1;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum < target) {
                    count += (right - left);
                    left++;
                }
                else {
                    right--;
                }
            }
        }
        return count;
    }
}
