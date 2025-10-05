package learning;

@FunctionalInterface
interface Calculator {
    void addElememt(int i ,int j);
}

public class CalculatorImp{
    public static void main(String[] args) {
        Calculator c  = (x,y) -> System.out.println(x+y);
        c.addElememt(4,5);
    }
}
