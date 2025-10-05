package learning.buildLogic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {1,8,9,3,5};
        int target =13;
        Map<Integer,Integer> map = new HashMap();
        for(int i=0;i<arr.length;i++){
            int temp = target-arr[i];
            if(!map.containsKey(temp)){
                map.put(arr[i], i);
            }
            else {
                System.out.println(Arrays.toString(new int[]{map.get(temp),i}));
            }
        }
    }
}
