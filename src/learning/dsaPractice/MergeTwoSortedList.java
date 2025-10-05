package learning.dsaPractice;

public class MergeTwoSortedList {
    public static void main(String[] args) {
        ListNodes listNode = new ListNodes(1);
        listNode.next= new ListNodes(2);
        listNode.next.next = new ListNodes(4);
        ListNodes listNode1 = new ListNodes(1);
        listNode1.next= new ListNodes(3);
        listNode1.next.next = new ListNodes(4);
       // int[] list2 = {1,3,4};
        ListNodes nodes = mergeTwoList(listNode,listNode1);
        System.out.println(nodes.val + " ");
        System.out.println(nodes.next.val + " ");
        System.out.println(nodes.next.next.val + " ");
        System.out.println(nodes.next.next.next.val + " ");
        System.out.println(nodes.next.next.next.next.val + " ");
        System.out.println(nodes.next.next.next.next.next.val + " ");


    }
    public static class ListNodes {
        int val;
        ListNodes next;
        ListNodes() {}
        ListNodes(int val) { this.val = val; }
        ListNodes(int val, ListNodes next) { this.val = val; this.next = next; }
    }
    private static ListNodes mergeTwoList(ListNodes list1, ListNodes list2) {
        ListNodes listNode = new ListNodes(0);
        ListNodes temp =listNode;
        while (list1!=null && list2!=null){
            if(list1.val<=list2.val){
                temp.next = list1;
                list1 = list1.next;
            }
            else {
                temp.next = list2;
                list2 = list2.next;
            }
            temp = temp.next;
        }
        temp.next = list1!=null ?list1 :list2;
        return listNode.next;
    }
}
