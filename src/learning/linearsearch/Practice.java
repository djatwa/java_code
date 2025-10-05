package learning.linearsearch;

import java.util.Arrays;

public class Practice {
    public static void main(String[] args) {
        int[][] arr ={
                {1,2,56,7},
                {234,4,65,7,8},
                {374,494,2346}
        };
        int tagget = 65;
        int[] ans  = serchEmenet(arr,tagget);
        System.out.println(Arrays.toString(ans));
        int ans2  = maxEmenet(arr);
        System.out.println(ans2);
    }

    private static int maxEmenet(int[][] arr) {
        int element = arr[0][0];
        for(int row=0;row<arr.length;row++){
            for(int col = 1;col<arr.length;col++){
                if(element<arr[row][col]){
                    element = arr[row][col];
                }
            }
        }
        return element;
    }

    private static int[] serchEmenet(int[][] arr,int target) {

        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr.length;col++){
                int element = arr[row][col];
                if(element==target){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }

}
