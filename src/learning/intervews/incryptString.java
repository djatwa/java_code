package learning.intervews;

import java.util.*;

public class incryptString {
    public static void main(String[] args) {
      String str = "3[a][c]2[bc]";
      Stack<Character> stack = new Stack<>();
      for(char ch : str.toCharArray()) {
          if (ch != ']') {
              stack.push(ch);
          } else {
              StringBuilder insider = new StringBuilder();
              while (!stack.isEmpty() && stack.peek() != '[') {
                  insider.insert(0, stack.pop());
              }
              stack.pop();
              StringBuilder number = new StringBuilder();
              while (!stack.isEmpty() && Character.isDigit(stack.peek())) {
                  number.insert(0, stack.pop());
              }
              int repate = number.length() > 0 ? Integer.parseInt(number.toString()) : 1;
              String repeted = insider.toString().repeat(repate);
              for (char c : repeted.toCharArray()) {
                  stack.push(c);
              }
          }
      }
      StringBuilder result= new StringBuilder();
      for(char ch:stack){
          result.append(ch);
      }
        System.out.println(result.toString());
      }

    }

