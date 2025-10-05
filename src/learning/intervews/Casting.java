package learning.intervews;

import java.util.Stack;

import java.util.Stack;

public class Casting {
    public static boolean decode(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ch:s.toCharArray()){
                if(ch=='[' || ch=='{' || ch=='('){
                    stack.push(ch);
                } else if (ch==']' || ch=='}' || ch==')') {
                    if(stack.isEmpty()){
                        return false;
                    }
                    char open = stack.pop();
                    if((ch=='}' && open!='{') || (ch==']' && open!='[') || (ch=='(' && open!=')')){
                        return false;
                    }
                }
        }
        return stack.isEmpty();


    }

    public static void main(String[] args) {
        String input = "3[a][c]2[bc]";
        System.out.println(decode("{[]}"));
        System.out.println(decode("{[])}"));
        System.out.println(decode("{[}]"));
    }
}
