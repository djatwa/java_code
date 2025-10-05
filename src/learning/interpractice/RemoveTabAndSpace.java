package learning.interpractice;

public class RemoveTabAndSpace {
    public static void main(String[] args) {
        String s= "dinesh   jatwa ";
        s = s.replaceAll("\\s","");
        System.out.println(s);
    }
}
