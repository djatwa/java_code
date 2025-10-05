package interview;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Wisen {
    public static void main(String[] args) {
        String str = "{}{";
        Stack<Character> stack = new Stack<>();
        for(char ch:str.toCharArray()){
            if(ch=='{'){
                stack.push(ch);
            }
            else if(ch=='}'){
                if(stack.isEmpty()){
                    System.out.println(false);
                    break;
                }
                stack.pop();
            }
        }
        System.out.println(stack.isEmpty());
    }
}
