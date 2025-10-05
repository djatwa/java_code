package learning.linearsearch;

public class StringSearch {
    public static void main(String[] args) {
        String str = "dinesh";
        char target = 'e';
        for (int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                System.out.println(i);
                break;
            }
        }
    }
}
