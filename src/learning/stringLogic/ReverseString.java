package learning.stringLogic;

public class ReverseString {
    public static void main(String[] args) {
        String str = "dinesh";
        char[] ch = str.toCharArray();
        int size = str.length();
        char[] reverse = new char[size];
        int i=0;
        while (i!=size){
            reverse[i] = ch[size-1-i];
            i++;
        }
        System.out.println(reverse);
    }
}
