package learning.dsaPractice;
//leetcode 11 the TC of this code o(n2)
public class MaxWaterStorage {
    public static void main(String[] args) {
        int[] arr = {1,8,6,2,5,4,8,3,7};
        System.out.println(findMaWaterContainer(arr));
    }

    private static int findMaWaterContainer(int[] height) {
        int maxWaterStorage=0;
        for(int i=0;i<height.length;i++){
            for(int j=i+1;j< height.length;j++){
                ///width of container
                int width = j-i;
                int hights= Math.min(height[i],height[j]);
                int area = width*hights;
                maxWaterStorage = Math.max(maxWaterStorage,area);
            }
        }
        return maxWaterStorage;
    }
}
