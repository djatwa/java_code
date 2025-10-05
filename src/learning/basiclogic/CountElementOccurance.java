package learning.basiclogic;

import java.util.*;

public class CountElementOccurance {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,1,3,8,9};
       // List<int[]> list = Arrays.asList(arr);
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i], 1);
            }
            else {
                map.put(arr[i],map.get(arr[i])+1);
            }
        }
        System.out.println(map);
    }
}
