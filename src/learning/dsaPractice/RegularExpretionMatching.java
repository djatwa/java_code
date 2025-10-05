package learning.dsaPractice;

public class RegularExpretionMatching {
    public static void main(String[] args) {
        String s = "aa";
        String p = "a";
        checkExpression(s,p);
    }

    private static boolean checkExpression(String s, String p) {
        for(int i=0;i<p.length();i++){
            char ch = p.charAt(i);
            char ch2 = p.charAt(i+1);
            if(i==0){
                if(ch=='*'){
                    if(p.contains("")){

                    }
                }
            }
        }
        return  false;
    }
}
