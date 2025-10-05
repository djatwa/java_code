package interview;

public interface TestBasic {
    void test(int i);
}
interface TestBasic1 {
    int test(double i);
}
class test implements  TestBasic,TestBasic1{

    @Override
    public void test(int i) {

    }
    @Override
    public int test(double j) {
        return 0;
    }

}
