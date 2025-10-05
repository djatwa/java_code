package learning.dsaPractice;

//LeetCode 5
public class PalindrominSubString {
    public static void main(String[] args) {
        String s = "babad";
        System.out.println(longestPalindrom(s));

    }

    private static String longestPalindrom(String s) {
        if(s==null || s.length()<1) return " ";
        int start=0,end=0;
        for(int i=0;i<s.length();i++){
            int len1 = expandArroundcenter(s,i,i);
            int len2 = expandArroundcenter(s,i,i+1);
            int len = Math.max(len1,len2);
            if(len>end-start){
                start = i-((len-1)/2);
                end = i+(len/2);
            }
        }
        return s.substring(start,end+1);
    }

    private static int expandArroundcenter(String s, int left, int right) {
        while (left>=0 && right <s.length() && s.charAt(left)== s.charAt(right)){
            left--;
            right++;
        }
        return right-left+1;

    }
}
