package learning.linkList;

public class DLL {

    private Node head;
    private Node tail;
    private int size;
    private class Node{
        int val;
        Node next;
        Node prev;

        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }

        public Node(int val) {
            this.val = val;
        }
    }
    public void addNodeDLL(int val){
        Node node = new Node(val);

        node.next = head;
        if(head!=null) {
            head.prev = node;
        }
        node.prev = null;
        head = node;
        size++;
    }
    public void display(){
        Node node = head;
        Node last =null;
        for (int i=0;i<size;i++){
            System.out.print(node.val+" -> ");
            last = node;
            node = node.next;
        }
        System.out.println("End");
        for(int i=0;i<size;i++){
            System.out.print(last.val + "-> ");
            last = last.prev;
        }
        System.out.println("last");
    }

}

