package learning.intervews;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Brillo {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int size = arr.length+1;
        int ext = size*(size+1)/2;
        int total = Arrays.stream(arr).sum();
        System.out.println(ext-total);
        //int size = arr.length;
        //IntStream.range()
        /*String str = "Java is Fun";

        System.out.println(Arrays.stream(str.split(" ")).
                map(word-> new StringBuilder(word).reverse()).collect(Collectors.toList()));*/

       // o/p : 1,9
    }

   /* private static int binarySearchOps(int[] arr, int numberToFind) {
        int start = 0;
        int end = arr.length-1;
        while (start<end){
            int mid = start+(end-start)/2;
           *//* if(numberToFind==arr[mid]){
                return mid;
            }*//*
            if(numberToFind>arr[mid]){
                start = mid+1;
            } else if (numberToFind<arr[mid]) {
                end = mid-1;
            }
            else {
                return mid;
            }
        }
        return getMinElemnt(arr,numberToFind);
    }

    private static int getMinElemnt(int[] arr, int numberToFind) {
        int start = 0;
        int end = arr.length-1;
        if(numberToFind<=0 && numberToFind==1){
            return 0;
        }
        while (start<end){
            int mid = start+(end-start)/2;
            if(numberToFind>arr[mid]){
                start = mid+1;
            } else  {
                end = mid-1;
            }

        }
        return end;
    }*/
}
