package learning.dsaPractice;

public class RemoveLastNode {

     ListNode head;
      public static class ListNode {
          int val;
          ListNode next;
          ListNode() {}
          ListNode(int val) { this.val = val; }
          ListNode(int val, ListNode next) { this.val = val; this.next = next; }
      }

    public static void main(String[] args) {
          int input = 2;
        ListNode node = new ListNode(1);
        node.next = new ListNode(2);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(4);
        node.next.next.next.next = new ListNode(5);
        RemoveLastNode removeLastNode = new RemoveLastNode();
        ListNode nodeAns = removeLastNode.removeNode(node,input);
        System.out.println(nodeAns.val+ " ");
        System.out.println(nodeAns.next.val+ " ");
        System.out.println(nodeAns.next.next.val+ " ");
        System.out.println(nodeAns.next.next.next.val+ " ");
    }

    private ListNode removeNode(ListNode head,int n) {
       ListNode node = new ListNode(0,head);
       ListNode dummy = node;
       for(int i=0;i<n;i++){
           head = head.next;
       }
       while (head!=null){
           head = head.next;
           dummy = dummy.next;
       }
        dummy.next = dummy.next.next;
       return node.next;
    }


}
