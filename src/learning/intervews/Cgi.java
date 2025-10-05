package learning.intervews;

@FunctionalInterface
public interface Cgi {
    void sayHellow();
    default void test(){
        System.out.println("hello");
    }

}

class MyClass implements Cgi{
    @Override
    public void sayHellow() {
        System.out.println("test");
    }

    public static void main(String[] args) {
        MyClass myClass  = new MyClass();
        myClass.sayHellow();

    }
}
