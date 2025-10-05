package learning.binarysearch.Binary2DArray;

import java.util.Arrays;

//matrix is not sorted in row vise and column wise
public class BinarySearch2DArray {
    public static void main(String[] args) {
        int[][] arr = {{10,20,30,40},{15,25,35,45},{28,29,37,49},{33,34,38,59}};
        int target = 59;
        //case 1 if elements is == to target
        //case 2 if element is < target r++
        //case 3 if element is > target c--
        System.out.println(Arrays.toString(findBinary2DArraySearch(arr,target)));
    }

    private static int[] findBinary2DArraySearch(int[][] arr,int targ) {
        int r=0;
        int c= arr.length-1;
        while (r<arr.length-1 && c>=0){
            if(arr[r][c]==targ){
                return new int[]{r,c};
            }
            if(arr[r][c]<targ){
                r++;
            }
            else {
                c--;
            }
        }
        return new int[]{-1,-1};

    }
}
