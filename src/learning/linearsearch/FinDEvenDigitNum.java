package learning.linearsearch;

public class FinDEvenDigitNum {
    public static void main(String[] args) {
        int[] arr = {12,245,2,6,7896};
        System.out.println(findNumber(arr));
    }

    private static int findNumber(int[] arr) {
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(evenNumber(arr[i])){
                count++;
            }
        }
        return count;
    }

    private static boolean evenNumber(int n) {
        int count = 0;
        while(n>0){
            count++;
            n = n/10;
        }
        if(count%2==0){
            return true;
        }
        else return false;
    }
}
