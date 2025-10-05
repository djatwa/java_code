package learning.stringLogic;

public class CheckStringContainfDigit {
    public static void main(String[] args) {
        String str = "dinesh";
        char[] ch = str.toCharArray();
        int size = str.length();
        int i=0;
        while (i!=size){
            if(ch[i]>='0' && ch[i]<='9'){
                i++;
            }
            else {
                System.out.println("th String not contains integer");
                System.exit(0);
            }
        }
        System.out.println("intger is there");
    }
}
