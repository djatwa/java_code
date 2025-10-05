package learning.intervews;

public class AutoDesk {
    public static void main(String[] args) {
        String str = "a)b(c)d";
        String result = fixParenthis(str);
        System.out.println(result);
    }

    private static String fixParenthis(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        int balance = 0;
        for(char ch : str.toCharArray()){
            if(ch=='('){
                balance++;
                stringBuilder.append(ch);
            } else if (ch ==')') {
                if(balance>0) {
                    balance--;
                    stringBuilder.append(ch);
                }
            }
            else {
                stringBuilder.append(ch);
            }
        }
        StringBuilder result = new StringBuilder();
        for(int i=stringBuilder.length()-1;i>=0;i--){
            char c = stringBuilder.charAt(i);
            if(c=='(' && balance>0){
                balance--;
            }
            else {
                if(c==')') balance++;
                result.append(c);
            }
        }
        return  result.reverse().toString();
    }
}
