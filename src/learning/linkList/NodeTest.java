package learning.linkList;

public class NodeTest {
    private Node tail;
    private Node head;
    private int size;

    public NodeTest() {
        this.size = size;
    }

    public class Node{
        int val;
        Node next;


        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }

        public Node(int x) {
            val = x;
            next = null;
        }
    }
    public void addNode(int val){
        Node node  = new Node(val);
        node.next = head;
        head = node;
        if(tail==null){
            tail=head;
        }
        size++;
    }
    public void display(){
        Node node = head;
        for(int i=0;i<size;i++){
            System.out.print(node.val + "-> ");
            node = node.next;
        }
        System.out.println("End");
    }
    public void addNodeLast(int val){
        if(tail==null){
            addNode(val);
            return;
        }
        Node node= new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }
    public void addNodeAnyIndex(int val,int index){
        if(index==0){
            addNode(val);
            return;
        }
        if(index == size){
            addNodeLast(val);
            return;
        }
        Node temp = head;
        for (int i=1;i<index;i++){
            temp = temp.next;
        }
        Node node = new Node(val,temp.next);
        temp.next = node;
        size++;
    }

    public void deleteFirstNode(){
        if(head==null){
            tail=null;
        }
        head = head.next;
        size--;
    }
    public void deleteLastNode(){
        if(size<=1){
            deleteFirstNode();
            return;
        }
        Node secondLast  = getSecondLastNode(size-1);
        tail = secondLast;
        tail.next = null;
        size--;
    }
    public void deleteAnyNode(int index){
        if(index==0){
            deleteFirstNode();
            return;
        }
        if(index==size-1){
            deleteLastNode();
            return ;
        }
        Node secondNode = getSecondLastNode(index-1);
        secondNode.next = secondNode.next.next;
        size--;
    }

    public Node findValue(int val){
        Node temp = head;
        for(int i=0;i<size;i++){
            if(temp.val==val){
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }
    public void removeDuplicate(){
        Node temp = head;
        for(int i=0;i<size;i++){
            if(temp.next!= null && temp.val== temp.next.val){
                temp.next = temp.next.next;
                size--;
            }
            else {
                temp = temp.next;
            }
            tail = temp;
            tail.next = null;
        }
    }
    public static NodeTest merge(NodeTest first, NodeTest second){
        Node f = first.head;
        Node s = second.head;
        NodeTest ans = new NodeTest();
        while(f!=null & s !=null){
            if(f.val<s.val){
                ans.addNode(f.val);
                f = f.next;
            }
            else {
                ans.addNode(s.val);
                s = s.next;
            }
        }
        while (f!=null){
            ans.addNode(f.val);
            f = f.next;
        }
        while (s!=null){
            ans.addNode(s.val);
            s = s.next;
        }
        return ans;
    }

    public  boolean findCycleListFlag(Node head){
        Node fast = head;
        Node slow = head;
        while (fast!=null && slow != null){
             fast = fast.next.next;
             slow = head.next;
             if(fast==slow){
                 return true;
             }
        }
        return false;
    }
    private Node getSecondLastNode(int index) {
        Node temp = head;
        for(int i=0;i<index;i++){
            temp = temp.next;
        }
        return temp;
    }
}
