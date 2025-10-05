package learning.dsaPractice;

import java.util.Stack;

//LeetCode 20
public class ValidParentheses {
    public static void main(String[] args) {
        String s = "()";
        System.out.println(isValid(s));
    }

    private static boolean isValid(String s) {
        String opening = "({[";
        String closing = ")}]";
        Stack<Character> stack = new Stack<>();
        for(char ch:s.toCharArray()){
            if(opening.indexOf(ch)!=-1){
                stack.push(ch);
            }
            else {
                if(stack.size()==0){
                    return false;
                }
                char temp =stack.pop();
                if(getValue(ch)!=temp){
                    return false;
                }
            }
        }
        return stack.size()==0;
    }

    public static char getValue(char ch){
        switch (ch){
            case ')' : return '(';
            case ']' : return '[';
            case '}' : return '{';
            default:return ' ';
        }
    }
}
