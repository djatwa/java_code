package learning.intervews;

class LL {
    Node head;
    Node tail;
  class Node{
      public Node(int val) {
          this.val = val;
      }

      int val;

      public Node(int val, Node next) {
          this.val = val;
          this.next = null;
      }

      Node next;

  }
  public void addFirst(int val){
      Node node = new Node(val);
      node.next = head;
      head = node;
      if(tail==null){
          tail=head;
      }
  }
  public void display(){
      Node temp = head;
      while (temp!=null) {
          System.out.print(temp.val + " -> ");
          temp = temp.next;
      }
      System.out.println("END");
  }

  public void addLast(int val){
      Node node = new Node(val);
      tail.next = node;
      tail = node;
  }
  public void removeDup(){
      Node prev = head;
      Node curr = head.next;
      while (curr!=null){
          if(prev.val==curr.val){
              prev.next = curr.next;
              curr = curr.next;
          }
          else {
              prev = curr;
              curr = curr.next;
          }
      }
  }

    public static void main(String[] args) {
      LL ll = new LL();
      ll.addFirst(20);
      ll.addFirst(10);
      ll.addFirst(10);
      ll.display();
      ll.addLast(30);
      ll.addLast(30);
      ll.display();
      ll.removeDup();
      ll.display();
    }
}

