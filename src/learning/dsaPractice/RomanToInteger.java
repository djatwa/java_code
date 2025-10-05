package learning.dsaPractice;

public class RomanToInteger {
    public static void main(String[] args) {
        String s = "III";
        System.out.println(getRomanToInt(s));

    }

    private static int getRomanToInt(String s) {
        int size = s.length();
        int sum=0;
        for(int i=0;i<size;i++){
            char ch = s.charAt(i);
            if((i+1)<size && getVal(ch)<getVal(s.charAt(i+1))){
                sum = sum -getVal(ch);
            }
            else {
                sum = sum +getVal(ch);
            }
        }
        return sum;
    }

    public static int getVal(char ch){
        switch (ch){
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default : return 0;
        }
    }

}
