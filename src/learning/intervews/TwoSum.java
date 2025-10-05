package learning.intervews;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2,7,11,15};
        int target = 18;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int diff = target-arr[i];
            if(!map.containsKey(diff)){
                map.put(arr[i],i);
            }
            else {
                System.out.println(Arrays.toString(new int[]{map.get(diff),i}));
            }
        }
        System.out.println("no two sum eqaul to target "+  target);
    }


}
