package learning.buildLogic;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class BuySellStock {
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,3};
        HashSet<Integer> hashSet = new HashSet<>();
        for(int i=0;i< arr.length;i++){
            if(!hashSet.contains(arr[i])){
                hashSet.add(arr[i]);
            }
            else {
                System.out.print(arr[i]);
                hashSet.remove(arr[i]);
            }
        }
    }
}
