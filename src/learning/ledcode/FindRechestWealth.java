package learning.ledcode;
//find rechest wealth person
public class FindRechestWealth {
    public static void main(String[] args) {
        int [][] arr = {{1,2,3},
                {3,2,1},{4,5,7}};
        System.out.println(findPerson(arr));
    }

    private static int findPerson(int[][] arr) {

        int ans = Integer.MIN_VALUE;
        for(int row=0;row<arr.length;row++){
            int temp =0;
            for(int col=0;col<arr[row].length;col++){
                temp +=arr[row][col];
            }
            if(temp>ans){
                ans = temp;
            }
        }
        return ans;
    }
}
