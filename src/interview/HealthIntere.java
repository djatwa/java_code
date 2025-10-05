package interview;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HealthIntere {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 2, 3, 1, 0, 3, 1};
        int low = 0, mid = 0, high = arr.length - 1, high3 = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0:
                    // Swap arr[low] and arr[mid]
                    int temp0 = arr[low];
                    arr[low] = arr[mid];
                    arr[mid] = temp0;
                    low++;
                    mid++;
                    break;

                case 1:
                    mid++;
                    break;

                case 2:
                    // Just move forward
                    mid++;
                    break;

                case 3:
                    // Swap arr[mid] and arr[high3]
                    int temp3 = arr[mid];
                    arr[mid] = arr[high3];
                    arr[high3] = temp3;
                    high3--;
                    high = Math.min(high, high3); // Ensure high doesn't go beyond high3
                    break;
            }
        }

        int start = low;
        int end = high3;
        mid = start;

        while (mid <= end) {
            switch (arr[mid]) {
                case 1:
                    mid++;
                    break;

                case 2:
                    int temp = arr[mid];
                    arr[mid] = arr[end];
                    arr[end] = temp;
                    end--;
                    break;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

}

//class HealthedegException extends
