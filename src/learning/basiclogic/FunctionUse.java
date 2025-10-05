package learning.basiclogic;

import java.util.Scanner;

public class FunctionUse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
         int sum = sumNum(num1,num2);
        System.out.println(sum);
    }

    private static int sumNum(int num1, int num2) {
        int temp = num1+num2;
        return temp;
    }
}
