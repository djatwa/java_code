package learning.linearsearch;

import java.util.Arrays;

public class TwoDArraySerch {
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

    private static int[] serchEmenet(int[][] arr, int tagget) {
        for (int row=0;row<arr.length;row++){
            for(int col = 0;col<arr[row].length;col++){
                //int [][] index = arr[row][col];
                if(arr[row][col]==tagget){
                    return new int[] {row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }
    private static int maxEmenet(int[][] arr) {
        int max = arr[0][0];
        for (int[] ints : arr) {
            for (int anInt : ints) {
                if (anInt > max) {
                    max = anInt;
                }
            }
        }
        return max;
    }
}
