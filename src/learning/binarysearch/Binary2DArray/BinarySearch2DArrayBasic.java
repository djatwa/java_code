package learning.binarysearch.Binary2DArray;

import java.util.Arrays;

public class BinarySearch2DArrayBasic {
    public static void main(String[] args) {
        int[][] arr={{18,9,12},{36,-4,91},{44,33,16}};
        int target = 91;
        System.out.println(Arrays.toString(find2DArray(arr,target)));
    }

    private static int[] find2DArray(int[][] arr, int target) {
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]==target){
                    return new int[]{row,col};
                }
            }
        }
        return new int []{-1,-1};
    }
}
