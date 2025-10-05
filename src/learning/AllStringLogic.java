package learning;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Map.Entry.comparingByValue;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class AllStringLogic {
    public static void main(String[] args) {
        String str = "spidermann";
        char ch = 's';
        //remove s from given string
        //str.chars().filter(i->i!=ch).mapToObj(j->String.valueOf((char)j)).collect(Collectors.joining());
        String s2 = str.chars().filter(i->i!=ch).mapToObj(a->String.valueOf((char) a)).collect(Collectors.joining());
        System.out.println(s2);
        //remove duplicate
        String s = str.chars().distinct().mapToObj(i->String.valueOf((char) i)).collect(Collectors.joining(""));
        System.out.println(s);
        // each character occurrence
        Map<Character, Long> list = str.chars().mapToObj(i-> (char) i).collect(groupingBy(Function.identity(), counting()));
        long maxcount = list.values().stream().mapToLong(Long::valueOf).max().orElse(0);
                list.entrySet().stream().filter(a->a.getValue()==1).forEach(o->System.out.println(o.getKey()+ ": " + o.getValue()));
        //System.out.println(list);
        /* Anagram
        String str = "he is ARADHYA";
        String str1 ="is he HRADAYA";
        str = str.toUpperCase();
        str1 = str1.toUpperCase();
        str = str.replaceAll(" ","");
        str1 = str1.replaceAll(" ","");
        char y[] = str.toCharArray();
        char a[] = str1.toCharArray();
        Arrays.sort(y);
        Arrays.sort(a);
        boolean flag = Arrays.equals(a,y);
        if(flag){
            System.out.println("its anagram");
        }
        else {
            System.out.println("its not anagram");
        }*/
        /* check string is integer or not
        String str = "12345a";
        int size = str.length();
        char y[] = str.toCharArray();
        int i=0;
        while(i!=size){
            if(y[i] >='0' && y[i] <= '9'){
                ++i;
            }
            else {
                System.out.println("its not integer");
                System.exit(0);
            }

        }
        System.out.println("its integer");*/
        /*upper case to lower case or lower case to upper case
        String str = "dinesh jatwa java";
        int size = str.length();
        char y[] = str.toCharArray();
        char a[] = new char[size];
        y[0] = (char) (y[0]-32);
        int i=1;
        while (i!=size){
            if(y[i] == ' ') {
                y[i+1] = (char) (y[i+1] - 32);
            }
            ++i;
        }
        System.out.println(y);*/
        /*//Palindrom
        String str = "toO Hot to hoot";
        str= str.replaceAll(" ","");
        str = str.toLowerCase();
        char y[] = str.toCharArray();
        int size = y.length;
        char a[] = new char[size];
        int i = 0;
        String reverseString = Stream.of(str).map(word->new StringBuilder(word).reverse()).collect(Collectors.joining(""));
        System.out.println(reverseString);
        while (i != size) {
            a[size - 1 - i] = y[i];
            ++i;
        }
        i=0;
        while (i!=size){
            if(a[i] != y[i]){
                System.out.println("its not palindrom");
                System.exit(0);
            }
            else {
                ++i;
                continue;
            }

        }
        System.out.println("its palindrom");
        System.out.println(a);*/
        /* // check length of string without predefine method
        String str = "dinesh jatwa";
        str = str.concat("\0");
        char[] ch = str.toCharArray();
        int count=0;
        int i=0;
        while(ch[i] != '\0'){
            ++count;
            ++i;
        }
        System.out.println(count);*/

        //System.out.println(c);
       /*
        /* panagram
        */
        //char a[] = s2.toCharArray();
        //Arrays.sort(y);
        //Arrays.sort(a);
        //Boolean flag = Arrays.equals(a,y);
        //if(flag == true){
        //  System.out.println("it is anagram");
        //}
        //else System.out.println("its not anagram");
    }

       /* checK string is interger or not
       String s= "12345a";
        char y[] = s.toCharArray();
        int size =s.length();
        int i=0;
        while (i!=size){
            if(y[i] >='0' && y[i] <='9'){
                i++;
            }
            else {
                System.out.println("not integer series");
                System.exit(0);
            }
        }
        System.out.println("it is integer series");*/








        /*int n = 10;
        int num1 = 0, num2 = 1;
        int temp = 0;
        while (temp <= n) {
            System.out.print(num1 + " ");
            int num3 = num2 + num1;
            num1 = num2;
            num2 = num3;
            temp = temp + 1;*/
        /*String s= "too hot to hot";
        //s= s.replace(" ","");
        char y[] = s.toCharArray();
        int size  = s.length();
        y[0] = (char) (y[0]-32);
        char a[] = new char[size];
        int i=1;
        while (i!=size){
                if(y[i] == ' ') {
                    y[i+1] = (char) (y[i+1] - 32);
                }
            i++;
        }

        *//*i=0;
        while (i!=size){
            if(a[i] != y[i]){
                System.out.println("its not pelindrom");
                System.exit(0);
            }
            else {
                i++;
                continue;
            }

        }*//*
        System.out.println("its a pelindrom");
        System.out.println(y);
        System.out.println(a);*/





     /*private static void fib(int n) {
        int num1 = 0, num2 = 1;
        int temp = 0;
        while (temp <= n) {
            System.out.print(num1 + " ");
            int num3 = num2 + num1;
            num1 = num2;
            num2 = num3;
            temp = temp + 1;
        }
    }*/
    //}
}
