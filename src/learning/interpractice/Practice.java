package learning.interpractice;

public class Practice {
    public static void main(String[] args) {
        String p = "121";
        int ip = Integer.parseInt(p);
        int result = ip;
        System.out.println(ip);
        int temp=0;
        while(result>0){
            int rem  =result%10;
            temp = temp*10+rem;
            result = result/10;
        }
        if(ip==temp){
            System.out.println("its palindrom");
        }
        else System.out.println("its not palindrom");
    }
}
