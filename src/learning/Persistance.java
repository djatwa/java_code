package learning;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Persistance {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
       // int firstElemnt = sc.nextInt();
        List<Integer> list  = Arrays.asList(1,4,10,2,4,20,50);
        List<Integer> oddNumber = list.stream().sorted().filter(i->i%2!=0).collect(Collectors.toList());
        System.out.println(oddNumber);
        List<Integer> evenNumber = list.stream().sorted().filter(i->i%2==0).collect(Collectors.toList());
        System.out.println(evenNumber);

    }
}
