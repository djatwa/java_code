package learning.linearsearch;

public class LinerSearch {
    public static void main(String[] args) {
        int[] arr = {18,12,14,9,77,24};
        int target = 14;
        boolean ans= searchs(arr,target);
        System.out.println(ans);
    }

    private static boolean searchs(int[] arr, int target) {
        for(int i=0;i<arr.length;i++){
            int element = arr[i];
            if(element==target){
                return true;
            }
       }
        return false;

    }

}
