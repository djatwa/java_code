package learning.intervews;

class Link {
    Node head;
    Node tail;

    static class Node{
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
        Node node  = new Node(val);
        node.next = head;
        head = node;
        if(tail==null){
            tail = head;
        }
    }
    public void addLast(int val){
        Node node = new Node(val);
        tail.next = node;
        tail = node;
    }
    public void display(){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.val + " -> ");
            temp  = temp.next;
        }
        System.out.println("END");
    }
    public void removedup(){
        Node prev = head;
        Node curr = head.next;
        while (curr!=null){
            if(prev.val==curr.val){
                prev.next = curr.next;
                curr = curr.next;
            }
            else {
                prev  = curr;
                curr = curr.next;
            }
        }
    }

    public int deleteFirst(){
        int val = head.val;
        head = head.next;
        if(head==null){
            tail=null;
        }
        return val;
    }

    public void deleteLast(){
        if(head==null){
            return;
        }
        if(head==tail){
            head = tail = null;
            return;
        }
        Node temp = head;
        while (temp.next!=tail){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }

    public static void main(String[] args) {
        Link link = new Link();
        link.addNode(10);
        link.addNode(20);
        link.addNode(20);
        link.addNode(30);
        link.display();
        link.addLast(50);
        link.display();
        link.removedup();
        link.display();
        link.deleteFirst();
        link.display();
        link.deleteLast();
        link.display();
        int[] list1Values = {1, 3, 5, 7};
        int[] list2Values = {2, 4, 6, 8};

        Node listNode1 = createList(list1Values);
        Node listNode2 = createList(list2Values);
        Node dummy = new Node(1);
        Node merge = dummy;
        while (listNode1!=null && listNode2!=null){
            if(listNode1.val<listNode2.val){
                merge.next = listNode1;
                listNode1 = listNode1.next;
            }
            else {
                merge.next = listNode2;
                listNode2 = listNode2.next;
            }
            if(merge.next==listNode1 && listNode1==null){
                merge.next = listNode2;
            }
            else {
                merge.next = listNode1;
            }
        }
        System.out.println(dummy.next);

    }

    public static Node createList(int[] list2Values) {
        Node dummy = new Node(0);
        Node curr = dummy;
        for(int val:list2Values){
            curr.next = new Node(val);
            curr = curr.next;
        }
        return dummy.next;
    }
}
