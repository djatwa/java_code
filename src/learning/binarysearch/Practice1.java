package learning.binarysearch;

 class Practice1 {
     int i=90;
    void test()
    {
        System.out.println("Practice1");
    }
 }
class Practice2 extends Practice1 {
     int j=70;
    void test()
    {
        System.out.println("Practice2");
    }
}class Practice3 extends Practice2 {
    int k=30;
}
class Test{
    public static void main(String[] args) {
        Practice1 practice1 = new Practice1();
        practice1.test();
        System.out.println(practice1.i);
        Practice1 practice2 = new Practice2();
        practice2.test();
        System.out.println(practice2.i);

    }
}
