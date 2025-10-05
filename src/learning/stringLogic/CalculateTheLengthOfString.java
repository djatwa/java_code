package learning.stringLogic;

public class CalculateTheLengthOfString {
    public static void main(String[] args) {
        String str = "dinesh";
        System.out.println(countLength(str));
    }

    private static int countLength(String str) {
        int count = 0;
        for(int i=0;i<str.length();i++){
            count++;
        }
        return count;
    }
}
