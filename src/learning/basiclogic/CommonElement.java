package learning.basiclogic;

import java.util.HashSet;

public class CommonElement {
    public static void main(String[] args) {
        int count=0;
        int[] arr1 = {7,3,9};
        int[] arr2 = {6,3,9,2,9,4};
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        for(int j=0;j<arr2.length;j++){
            if(set.contains(arr2[j])){
                count++;
                System.out.println(arr2[j] + " ");
                set.remove(arr2[j]);
            }

        }
        System.out.println(count);
    }
}
