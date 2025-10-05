package learning.buildLogic;

import java.util.Map;

public class findDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3,1};
        //int element = arr[0];
        int i=0;
        while (i<arr.length){
            int correct =arr[i]-1;
            if(arr[i]!=arr[correct]){
                int temp = arr[correct];
                arr[correct] = arr[i];
                arr[i] = temp;
            }
            i++;
        }
        for(int index=0;index<arr.length;index++){
            if(arr[index]!=index+1){
                System.out.println(true);
            }
        }
    }
}
