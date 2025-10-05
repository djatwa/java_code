package interview;

class Animal {
    int i=20;
    void myMethod() {
        System.out.println("Parent");
    }
}

class Monkey extends Animal {
    int i = 10;
    void myMethod() {
        System.out.println("Child");
    }
}

 class Test  {
    public void m1(Animal a) {
        System.out.println("Animal Version");
    }
    public void m1(Monkey a) {
        System.out.println("Monkey Version");
    }

    public static void main(String args[]) {
        Test t = new Test();
        Animal a = new Monkey();
        t.m1(a);
        Animal b = new Monkey();
        b.myMethod();
        System.out.println(b.i);
    }
}
