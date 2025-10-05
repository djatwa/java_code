package interview;

import java.util.Arrays;
import java.util.stream.IntStream;

public class SapInter {
    public static void main(String[] args) {
       int[] arr = {1,2,2,2,3,4,4,5,6,6};

        int res = removeDuplicate(arr);
        System.out.println(Arrays.toString(Arrays.copyOf(arr,res)));
       /* int[] res = Arrays.stream(queries).mapToInt(ranges-> IntStream.rangeClosed(ranges[0],ranges[1])
                .map(i->nums[i]).sum()).toArray();
        System.out.println(Arrays.toString(res));*/
    }
    public static int removeDuplicate(int[] arr){
        if(arr.length<=2) {
            return arr.length;
        }
        int i=0;
        int count=1;
        for(int j=1;j< arr.length;j++){
            if(arr[j] != arr[j-1]){
                count++;
                // arr[i] = arr[j];
            }
            else {
                count = 1;
            }
            if(count<=2){
                arr[j] = arr[i];
                i++;
            }
        }
        return i;
    }
}
