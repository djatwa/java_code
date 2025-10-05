package learning.dsaPractice;

public class MaxWaterStorageOn {
    public static void main(String[] args) {
        int[] arr = {1,8,6,2,5,4,8,3,7};
        System.out.println(findMaWaterContainer(arr));
    }

    private static int findMaWaterContainer(int[] height) {
        int maxWaterStorage=0;
        int lp=0,rp=height.length-1;
        while (lp<rp){
            int width = rp-lp;
            int h = Math.min(height[lp],height[rp]);
            int area = width*h;
            maxWaterStorage = Math.max(maxWaterStorage,area);
            if(height[lp]<height[rp]){
                lp++;
            }
            else {
                rp--;
            }
        }
        return maxWaterStorage;
    }
}
