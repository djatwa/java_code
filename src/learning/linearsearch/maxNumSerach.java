package learning.linearsearch;

public class maxNumSerach {
    public static void main(String[] args) {
        int[] arr = {18,12,-11,36,89};
        System.out.println(maxNum(arr));
    }

    private static int maxNum(int[] arr) {
        int element = arr[0];
        for(int i=1;i<arr.length;i++){
            if(element<arr[i]){
                element = arr[i];
            }
         }
        return element;
    }
}
