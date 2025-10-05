package learning.practice;

class LL {
    Node head;
    Node tail;
    class Node{
        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }

        public Node(int val) {
            this.val = val;
        }

        int val;
        Node next;

    }
    public void addNode(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;
        if(tail==null){
            tail=head;
        }
    }
    public void addLast(int val){
        if(head==null){
            addNode(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
    }
    public Node removeDup() {
        if (head == null) {
            return head;
        }
        Node priv = head;
        Node curr = head.next;
        while (curr != null) {
            if (priv.val == curr.val) {
                priv.next = curr.next;
                curr = curr.next;
            } else {
                priv = curr;
                curr = curr.next;
            }
        }
        return head;
    }
    public void display(){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("EOD");
    }

    public static void main(String[] args) {
        LL ll = new LL();
        ll.addNode(10);
        ll.addNode(10);
        ll.addNode(30);
        ll.addNode(50);
        ll.display();
        ll.addLast(40);
        ll.display();
        ll.removeDup();
        ll.display();
    }
}




