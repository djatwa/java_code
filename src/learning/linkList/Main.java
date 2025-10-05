package learning.linkList;

public class Main {
    public static void main(String[] args) {
        LL list = new LL();
        list.insertFirst(3);
        list.insertFirst(3);
        list.insertFirst(7);
        list.insertFirst(8);
        list.insertFirst(10);
        list.insertFirst(4);
        list.insertLast(21);
        list.insertLast(21);
        list.insertMid(100,3);
        list.display();
        list.deleteFirst();
        list.display();
        list.deleteLast();
        list.display();
        list.deleteMid(2);
        list.display();
        System.out.println(list.findNodeBasedOnValue(7));
        System.out.println("before duplicate");
        list.display();
        list.removeDuplicate();
        list.display();

    }


}
