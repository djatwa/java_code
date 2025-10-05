package learning.dsaPractice;
//LeetCode 4
// find middle element after merge both arrays
public class MergeTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {1,2};
        int [] arr2 = {3,4};
        double ans = mergeSortedArray(arr1,arr2);
        System.out.println(ans);
    }

    private static double mergeSortedArray(int[] arr1, int[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        int[] tempArray = new int[m+n];
        int i=0,j=0,k=0;
        while (i<m && j<n){
            if(arr1[i]<arr2[j]){
                tempArray[k] = arr1[i];
                i++;
            }
            else {
                tempArray[k] = arr2[j];
                j++;
            }
            k++;
        }
        while(i<m){
            tempArray[k] = arr1[i];
            i++;
            k++;
        }
        while(j<n){
            tempArray[k] = arr2[j];
            j++;
            k++;
        }
        if((m+n)%2!=0){
           return tempArray[(m+n)/2];
        }
        else {
            int x = (m+n)/2;
            double p = tempArray[x];
            double q = tempArray[x-1];
            return (p+q)/2;
        }
    }


}
