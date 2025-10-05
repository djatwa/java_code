package learning.dsaPractice;

public class PalindromNumber {
    public static void main(String[] args) {
        int x = -151;
        System.out.println(findPalindrom(x));
    }

    private static boolean findPalindrom(int x) {
        int temp = x;
        int sum=0;
        if(temp<0){
            return false;
        }
        while(temp!=0){
            int rem = temp%10;
            sum = sum*10+rem;
            temp = temp/10;
        }
        if(sum==x){
            return true;
        }
        else {
            return false;
        }
    }
}
