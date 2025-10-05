package learning.interpractice;

import java.util.*;
import java.util.stream.Collectors;

public class GridInte {
    public static void main(String[] args) {
    //Mango, Jackfruit, Gauva, Applie, Watermelon. Lichee, Pomogrenate
       /* 1) Sort list if string in descending order with length
        2) get the count of each word
        3) Remove the duplicates
        4) Print the duplicates
        5) Create an object and aggregate the value based on key*/

        /*List<String> strings = Arrays.asList("Mango","Jackfruit","Gauva","Applie","Watermelon","Lichee"
        ,"Pomogrenate");
        List<String> sortedString  = strings.stream().map(str->str.chars().sorted().collect(StringBuilder::new,StringBuilder::appendCodePoint,StringBuilder::append).toString())
                .sorted().collect(Collectors.toList());
        System.out.println(sortedString);*/
        List<String> strings = Arrays.asList("Mango","Jackfruit","Gauva","Applie","Watermelon","Lichee"
                ,"Pomogrenate","Mango");
        /*strings.sort(Comparator.comparingInt(String::length).reversed());
        System.out.println(strings);*/
      /*  Map<String,Long> wordCount = strings.stream().collect(Collectors.groupingBy(s->s,Collectors.counting()));
        *//*for(String words:strings){
            wordCount.put(words,wordCount.getOrDefault(words,0)+1);
        }*//*
        System.out.println(wordCount);*/
        //wordCount.forEach((words,count)->System.out.println(words+ ":" +count));
        List<String> duplicate = strings.stream().collect(Collectors.groupingBy(s->s,Collectors.counting())).entrySet().stream().
                filter(entry->entry.getValue()>1)
                .map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(duplicate);
        Set<String> uniqueString = new HashSet<>(strings);
        List<String> distrinctString = new ArrayList<>(uniqueString);
        System.out.println(distrinctString);

        //{{][[[](())]}}
        String s = "{{][[[](())]}}";
        boolean valid = isvalid(s);
        System.out.println(valid);
        //for()
    }
    public static boolean isvalid(String s){
        Stack<Character> stack = new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='{' || c=='[' || c=='('){
                stack.push(c);
            }
            else {
                if(stack.isEmpty()) return false;
                char top = stack.pop();
                if(c == '}'  && top != '{' || (c == ']' && top != '[') || (c == ')' && top != '(')){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

}
