package learning.linkList;

import java.util.HashSet;

public class LL {
    private Node head;
    private Node tail;
    private int size;
    public LL(){
        this.size = 0;

    }
    // find the head
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next=head;
        head=node;
        // ther size is one in that case tail=head
        if(tail==null){
            tail=head;
        }
        size +=1;
    }
    public void display(){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.val + " -> " );
            temp = temp.next;
        }
        System.out.println("End");
    }
    //insert the node at the last
    public void insertLast(int val){
        if(tail==null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail=node;
        size++;
    }
    public void insertMid(int val,int index){
        if(index==0){
            insertFirst(val);
            return;
        }
        if(index==size){
            insertLast(val);
            return;
        }
        Node temp = head;
        for(int i=1;i<index;i++){
                temp = temp.next;
        }
        Node node= new Node(val,temp.next);
        temp.next = node;
        size++;
    }
    public int deleteFirst(){
        int val =head.val;
        head = head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return val;
    }
    public Node  getSecondLastNode(int index){
        Node node = head;
        for(int i=0;i<index;i++){
            node = node.next;
        }
        return node;
    }
    public void removeDuplicate(){
        Node current = head;
        Node prev = null;
        HashSet hashSet = new HashSet();
        while (current!=null){
            if(hashSet.contains(current.val)){
                prev.next = current.next;
                //current.next = current;
            }
            else {
                hashSet.add(current.val);
                prev = current;
            }
            current = current.next;
        }
    }
    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        Node secondlast = getSecondLastNode(size-2);
        int val = tail.val;
        tail =secondlast;
        tail.next=null;
        return val;
    }
    public int deleteMid(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev = getSecondLastNode(index-1);
        int val = prev.next.val;///this way we will delete element value
        prev.next = prev.next.next;// it will becaome null
        return val;

    }
    public Node findNodeBasedOnValue(int val){
        Node node = head;
        while (node!=null){
            if(node.val==val){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    private class Node{
         int val;
         Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

}
