package learning.intervews;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Accolite {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1,4,7,2,8,43,20,null,11,100,21,41,32,null);
        System.out.println(l.stream().filter(i->String.valueOf(i).contains("1")).collect(Collectors.toList()));
    }

  /*  private static void moveZero(int[] arr) {
        int index=0;
        for(int num:arr){
            if(num != 0){
                arr[index++] = num;
            }
        }
        while (index<arr.length){
            arr[index++] = 0;
        }

    }*/
}
