package learning.interpractice;

public class ImpTest {
    public static void main(String[] args) {
       String str = "121";
       int left=0;
       int right=str.length()-1;
       while (left<right){
           if(str.charAt(left) != str.charAt(right)){
               System.out.println("its not palindrom");
               System.exit(0);
           }
           left++;
           right--;
       }
        System.out.println("its paliondromn");

    }

}
