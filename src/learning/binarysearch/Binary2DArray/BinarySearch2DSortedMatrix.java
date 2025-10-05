package learning.binarysearch.Binary2DArray;

import java.util.Arrays;

public class BinarySearch2DSortedMatrix {
    public static void main(String[] args) {
        int[][] metrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int target = 16;
        // case1 if elemets is == target its ans
        // case 2 if elements is > target ignore after rows
        // case if elemets is < target ignore above rows
        // int the ens two row will remaining
        // check two mid elemets are are matching with mid or not if not
        // than check remening column value using binary search
        System.out.println(Arrays.toString(findBinarySerach(metrix,target)));
    }
    static int[] simpleBinarySearch(int[][] metrix,int row,int cStart,int cEnd,int target){
        while (cStart<=cEnd){
            int mid = cStart+(cEnd-cStart)/2;
            if(metrix[row][mid]==target){
                return new int[] {row,mid};
            }
            if(metrix[row][mid]<target){
                cStart = mid+1;
            }
            else {
                cEnd = mid-1;
            }
        }
        return new int[] {-1,-1};
    }
    private static int[] findBinarySerach(int[][] metrix,int target) {
        int rows = metrix.length;
        int col = metrix[0].length;
        if(rows==1){
            return simpleBinarySearch(metrix,0,0,col-1,target);
        }
        //run the loop for two rows remaining
        int rowStart = 0;
        int rowEnd = metrix.length-1;
        int midCol = col/2;
        while(rowStart<(rowEnd-1)){//while this true its have more than two row
            int mid = rowStart+(rowEnd-rowStart)/2;
            if(metrix[mid][midCol]==target){
                return new int[] {mid,midCol};
            }
            if(metrix[mid][midCol]<target){
                rowStart = mid;
            }
            else {
                rowEnd= mid;
            }
        }
        //now we have two rows
        // check whether the target is in the col of 2 rows
        if(metrix[rowStart][midCol]==target){
            return new int[]{rowStart,midCol};
        }
        if(metrix[rowStart+1][midCol]==target){
            return new int[]{rowStart,midCol};
        }
        // other wise chweck in first half or secong half or third half
        if(target<=metrix[rowStart][midCol-1]){
            return simpleBinarySearch(metrix,rowStart,0,midCol-1,target);
        }
        //second half
        if(target>=metrix[rowStart][midCol+1] && target <=(metrix[rowStart][col-1])){
            return simpleBinarySearch(metrix,rowStart,midCol+1,col-1,target);
        }
        //third half
        if(target>=metrix[rowStart+1][midCol-1]){
            return simpleBinarySearch(metrix,rowStart+1,0,col-1,target);
        }
        else {
            return simpleBinarySearch(metrix,rowStart+1,midCol+1,col-1,target);
        }
    }
}
