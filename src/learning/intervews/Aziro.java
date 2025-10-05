package learning.intervews;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Aziro {
    public static void main(String[] args) {
               int[] arr1 = {5,4,3};
               int[] arr2 = {1,6,4};

               int max = Math.max(arr1.length,arr2.length);
               int[] revArr1  = IntStream.range(0,arr1.length).map(i->arr1[arr1.length-1-i]).toArray();
                int[] revArr2  = IntStream.range(0,arr2.length).map(i->arr2[arr2.length-1-i]).toArray();
                System.out.println(Arrays.toString(revArr1));
                System.out.println(Arrays.toString(revArr2));
                int n = arr1.length;
                int[] sum= new int[n];
                int carry=0;
                for(int i=0;i<n;i++){
                    int digtiArr1 = i<revArr1.length?revArr1[i]:0;
                    int digtiArr2 = i<revArr2.length?revArr2[i]:0;
                    int temp = digtiArr1+digtiArr2+carry;
                    sum[i] = temp%10;
                    carry = temp/10;
                }
                if(carry>0){
                    sum = Arrays.copyOf(sum,sum.length+1);
                    sum[sum.length-1] = carry;
                }
        System.out.println(Arrays.toString(sum));
       /* int[] finalSum = sum;
        int[] finalSum1 = sum;

        IntStream.range(0,sum.length).map(i-> finalSum[finalSum1.length-1-i]).toArray();
                System.out.println(Arrays.toString(sum));*/
                for(int num:sum){
                    System.out.print(num);
        }
            }
        }



