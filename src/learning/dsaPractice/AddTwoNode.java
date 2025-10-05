package learning.dsaPractice;

//LeetCode 2
public class AddTwoNode {
    public static class ListNode{
        int val;
        ListNode next;
        ListNode(){
        }
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode addTwoNum(ListNode l1, ListNode l2){
        ListNode temp = new ListNode(0);
        ListNode result = temp;
        int carry = 0;
        while (l1!=null || l2!=null){
            int sum = 0+carry;
            if(l1!=null){
                sum +=l1.val;
                l1 = l1.next;
            }
            if(l2!=null){
                sum += l2.val;
                l2 = l2.next;
            }
            carry = sum/10;
            sum = sum%10;
            temp.next = new ListNode(sum);
            temp = temp.next;
            if(carry==1){
                temp.next = new ListNode(1);
            }
        }
        return result.next;
    }

    public static void main(String[] args) {
        ListNode addTwoNode = new ListNode(9);
        addTwoNode.next=new ListNode(9);
        addTwoNode.next.next=new ListNode(9);
        addTwoNode.next.next.next=new ListNode(9);
        addTwoNode.next.next.next.next=new ListNode(9);
        addTwoNode.next.next.next.next.next=new ListNode(9);
        ListNode addTwoNode2 = new ListNode(9);
        addTwoNode2.next=new ListNode(9);
        addTwoNode2.next.next=new ListNode(9);
        addTwoNode2.next.next.next=new ListNode(9);
        AddTwoNode node = new AddTwoNode();
        ListNode ans = node.addTwoNum(addTwoNode,addTwoNode2);
        System.out.print(ans.val + " ");
        System.out.print(ans.next.val+ " ");
        System.out.print(ans.next.next.val+ " ");
        System.out.print(ans.next.next.next.val+ " ");
        System.out.print(ans.next.next.next.next.val+ " ");
        System.out.print(ans.next.next.next.next.next.val+ " ");
        System.out.print(ans.next.next.next.next.next.next.val+ " ");



    }
}
