package learning.interpractice;

public class Zensar {

    // reverse String
    public static void main(String[] args) {
        String str = "zensar";
        char[] ch = str.toCharArray();
        int length = str.length();
        char[] temp = new char[length];
        //char ch ;
        int i=0;
        while (i!=length){
          temp[i] = ch[length-i-1];
          i++;
        }
        System.out.println("reverse String " +String.valueOf(temp));
        // swap number//a b c
        int a=5;
        int b=10;
        a= a+b;
        b = a-b;
        a =a-b;
        System.out.println("swap two number "  + a);
        System.out.println("swap two number " + b);

        //fectorial number
        int j;
        int fact = 1;
        int num = 5;
        for(j=1;j<=num;j++){
            fact = fact*j;
        }
        System.out.println(fact);
    }
}