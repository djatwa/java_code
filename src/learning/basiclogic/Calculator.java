package learning.basiclogic;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            char ch = in.next().trim().charAt(0);
            if(ch=='+' || ch=='-'|| ch=='/'|| ch=='*' || ch =='%'){
                int num1 = in.nextInt();
                int num2 = in.nextInt();
                if(ch=='+'){
                    System.out.println(num1+num2);
                }
                if(ch=='-'){
                    System.out.println(num1-num2);
                }
                if(ch=='*'){
                    System.out.println(num1*num2);
                }
                if (ch =='/'){
                    if(num2 !=0){
                        System.out.println(num1/num2);
                    }
                }
                if(ch =='%'){
                    System.out.println(num1%num2);
                }
                else if(ch =='x' || ch =='X'){
                    break;
                }
            }
            else {
                System.out.println("Invalid input");
            }
        }
    }
}
