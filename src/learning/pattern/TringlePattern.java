package learning.pattern;

public class TringlePattern {
    public static void main(String[] args) {
        pattern(4);
    }

    private static void pattern(int n) {
        int col=0;
        for (int row=1;row<=n;row++){
            for ( col = row;col<=n-1;col++) {
                System.out.print(" ");
            }
            for (int index=row;index>0;index--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
