package learning.basiclogic;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tushday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thusday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
        }
        /*String fruit = sc.next();
        switch (fruit) {
            case "mango" -> System.out.println("king of fruit");
            case "Banana" -> System.out.println("faveruit fruit");
            case "Orange" -> System.out.println("Best fruit");
            default -> System.out.println("Its not fruit");*/

    }
}
