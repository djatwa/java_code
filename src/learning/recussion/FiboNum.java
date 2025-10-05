package learning.recussion;

public class FiboNum {
    public static void main(String[] args) {
        int n=5;
        System.out.println(findfibNum(5));

    }

    private static int findfibNum(int n) {
        if(n<2){
            return n;
        }
        return findfibNum(n-1)+findfibNum(n-2);

    }
}
