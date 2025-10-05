package learning.intervews;

@FunctionalInterface
public interface Brillos {
    void test(int a, int b);

}
 class FunctionImp {

     public static void main(String[] args) {
         Brillos brillos = (a,b) -> System.out.println(a+b);
         brillos.test(2,3);
     }


}
