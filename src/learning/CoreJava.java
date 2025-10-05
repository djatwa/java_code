package learning;

import java.util.HashSet;
import java.util.Set;

public class CoreJava {
    public static void main(String[] args) {
        int[] inputArray = {0, 0, 0, 0};
        int result = findSubArray(inputArray);
        System.out.println(result);
    }

    public static int findSubArray(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Invalidinput");
        }
        Set<Integer> uniqueElement = new HashSet<>();
        int start = 0;
        int count = 0;
       for(int i=0;i<array.length;i++){
               if(uniqueElement.contains(array[i])){
                       uniqueElement.remove(array[start]);
                       start++;
               }
               uniqueElement.add(array[i]);
               count+=(i-start+1);
       }
        return count;

    }

}