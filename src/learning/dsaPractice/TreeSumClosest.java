package learning.dsaPractice;

import java.util.Arrays;

public class TreeSumClosest {
    public static void main(String[] args) {
        int[] num = {-1,2,1,-4};
        int target = 1;
        System.out.println(getThreeSumClosest(num,target));
    }

    private static int getThreeSumClosest(int[] num, int target) {
        int ans = num[0]+num[1]+num[2];
        Arrays.sort(num);
        int n = num.length;
        for(int i=0;i+2<n;i++){
            int j=i+1,k=n-1;
            while (j<k){
                if(i>0 && num[i]==num[i-1]) continue;
                int sum = num[i]+num[j]+num[k];
                if(sum==target){
                    return sum;
                }//yadi starting 3 element ka sun (ans) ==sum than sum=ans
                if(Math.abs(sum-target) <Math.abs(ans-target)){
                    ans=sum;
                }
                if(sum<ans){
                    j++;
                }
                else {
                    k--;
                }
            }
        }
        return ans;
    }
}
