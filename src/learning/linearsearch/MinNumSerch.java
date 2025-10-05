package learning.linearsearch;

public class MinNumSerch {
    public static void main(String[] args) {
        int[] arr = {18,12,-11,36,89};
        System.out.println(minNum(arr));
    }

    private static int minNum(int[] arr) {
        int ans= arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]< ans){
                ans = arr[i];
            }
        }
        return ans;
    }
}
