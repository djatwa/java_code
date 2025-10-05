package learning;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JavaLogicCode {
    public static void main(String[] args) {

       String str = "GoodMorning";
        //print the number of occurance of each character
        //str.chars().stream().mapToObj(i->(char)i ).collect(Collectior.grouping(Fuction.Identify,Collectors.counting()))
        Map<Character, Long> s2 =str.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(s2);
        String s ="dineshjatwa";
        String s1 = s.chars().mapToObj(i->(char)i)
                        .distinct().map(String::valueOf).collect(Collectors.joining(""));
        System.out.println(s1);




         //matching elements in both the arrys
      /* int array1[] = {5,4,8,6,6,1,1};
        int array2[] = {9,3,4,7,1,6};
        List<Integer> str = Arrays.stream(array1).boxed().distinct().filter(i->
                Arrays.stream(array2).anyMatch(x->x==i)).collect(Collectors.toList());
        System.out.println(str);*/

         //find second highest number in array
      /*int a[] = {5,4,8,6,6,1,1};
        System.out.println(Arrays.stream(a).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());*/
         //retun all non repating chaharctor
       /* String s ="dineshjatwa";
        String s1 = s.chars().mapToObj(i->(char)i).distinct()
                        .map(String::valueOf).collect(Collectors.joining(""));
        System.out.println(s1);*/
        // Find first non repeting charactor
        /*String s = "dineeshjatwa";
        Character d = s.chars().mapToObj(i->(char)i).collect(
                Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,Collectors.counting())).entrySet()
                .stream().filter(i->i.getValue()==1).map(entry->entry.getKey())
                .findFirst().get();

        System.out.println(d);*/



       // find  repeting charactor in string
       /* String s = "dineeshjatwa";
       Map<Character, Long> s1 = s.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity()
       ,LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(i->i.getValue()>1
       ).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));

        System.out.println(s1);*/

       /* all non reapting charactor
        String s = "dineeshjatwa";
        Map<Character, Long> s1 =s.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity()
                       ,Collectors.counting()));
                      System.out.println(s1);*/
                /*.entrySet().stream().
                filter(d->d.getValue()>1L).
                map(entry->entry.getKey()).
                findFirst().get();*/

        /* pangram
        String s = "Pack my box with five dozen liquor jugs";
        s= s.replaceAll(" ","");
        s= s.toUpperCase();
        int size = s.length();
        char y[] = s.toCharArray();
        char a[] = {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        int i=0;
        while(i!=size){
            int index = y[i]-65;
            a[index] = 1;
            ++i;
        }
        i=0;
        while (i!=26){
            if(a[i]==1){
                ++i;
            }
            else {
                System.out.println("its is not pangram");
                System.exit(0);
            }
        }
        System.out.println("its pangram");*/


        /*//Anagram
        String s= "ARADYA";
        char y[] = s.toCharArray();
        String s1 = "HARDAYA";
        char a[] = s1.toCharArray();
        Arrays.sort(y);
        Arrays.sort(a);
        Boolean flag = Arrays.equals(y,a);
        if(flag){
            System.out.println("its is anagram");
        }
        else System.out.println("it is not anagdram");*/

        /*// Check String contain only integer value or not

        String s= "1234";
        char y[]  = s.toCharArray();
        int size = s.length();
        int i=0;
        while(i!=size){
            if(y[i] >='0' && y[i]<= '9'){
                i++;
            }
            else {
                System.out.println("String  contains non integer value ");
                System.exit(0);
            }
        }
        System.out.println("String  contains  integer value ");;*/


        /* //lower case to upper case
        String s= "too hot to hoot";
        char s1[]  = s.toCharArray();
        int size = s.length();
        s1[0] = (char) (s1[0]-32);
        int i=1;
        while (i!=size){
            if(s1[i]==' '){
                s1[i+1] = (char) (s1[i+1]-32);
            }
            i++;
        }
        System.out.println(s1);
       // String s1 = Stream.of(s).map(w->w.toUpperCase()).collect(Collectors.joining(""));
        System.out.println(s1);
       */


        /*//Pelindrom with java 8
        String s= "too hot to hoot";
        s = s.replaceAll(" ","");
        char y[] = s.toCharArray();
        int size = s.length();
        int i=0;
        String revStr = Stream.of(s).
                map(word ->new StringBuilder(word).reverse()).
                collect(Collectors.joining(""));
        System.out.println(revStr);
        System.out.println(s);
        if(s.equals(revStr)){
            System.out.println("its a pelindrom");
        }
        else System.out.println("its not pelindrom");*/



        /*// Reverse String
        String s= "dinesh";
        char y[] = s.toCharArray();
        int size = s.length();
        int i=0;
        char a[] = new char[size];
        while (i!=size){
            a[size-1-i] = y[i];
            i++;
        }
        String revstr = Stream.of(s)
                .map(word->new StringBuilder(word).reverse())
                .collect(Collectors.joining(" "));
        System.out.println(revstr);
        System.out.println(String.valueOf(a));*/




        /*    // Copying one  string into another
        String s= "dinesh";
        char y[] = s.toCharArray();
        int size = s.length();
        char a[] = new char[size];
        int i=0;
        while(i!=size){
           a[i] = y[i];
           i++;
        }
        System.out.println(String.valueOf(a));*/
    }
}
