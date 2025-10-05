package learning.dsaPractice;
//leetCode 12
public class IntegerToRoman {
    public static void main(String[] args) {
        int num=1200;
        System.out.println(intToRoman(num));
    }

    private static String intToRoman(int num) {
        int[] intCode = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] code = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<intCode.length;i++){
            while (num>=intCode[i]){
                sb.append(code[i]);
                // num=1200--(1200-1000)==200
                num -=intCode[i];
            }
        }
        return sb.toString();
    }
}
