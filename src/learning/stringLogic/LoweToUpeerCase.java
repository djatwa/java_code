package learning.stringLogic;

public class LoweToUpeerCase {
    public static void main(String[] args) {
        String str = "dinesh jatwa nagda";
        char[] ch = str.toCharArray();
        int i=0;
        int size = str.length();
        ch[0] = (char)(ch[0]-32);
        while (i!=size){
            if(ch[i] == ' '){
                ch[i+1] = (char) (ch[i+1]-32);
            }
            i++;
        }
        System.out.println(ch);
    }
}
