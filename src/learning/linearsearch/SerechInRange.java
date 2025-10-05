package learning.linearsearch;

public class SerechInRange {
    public static void main(String[] args) {
        int[] arr = {12,18,23,-17,-90,20};
        int target = 233,start=1,end=4;
        System.out.println(rangSerch(arr,target,start,end));
    }

    private static int rangSerch(int[] arr, int target, int start, int end) {

        for(int i=start;i<=end;i++){
            int element = arr[i];
            if(element==target){
                return i;
            }
        }
        return -1;
    }

}
