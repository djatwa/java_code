package learning.stringLogic;

public class CopyArray {
    public static void main(String[] args) {
        String str = "dinesh";
        char[] ch =  str.toCharArray();
        char[] newArray = new char[str.length()];
        int i=0;
        int size = str.length();
        while (i!=size){
            newArray[i] = ch[i];
            i++;
        }
        System.out.println(newArray);
     }
}
