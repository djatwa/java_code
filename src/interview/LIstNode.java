package interview;

class LIstNode {
    public LIstNode(int val) {
        this.val = val;
    }

    int val;

    public LIstNode(int val, LIstNode next) {
        this.val = val;
        this.next = next;
    }

    LIstNode next;

}

class RevereseNode{
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k=2;
        if(arr.length==0 || k<=0) return;
        LIstNode head = new LIstNode(arr[0]),curr=head;
        for(int i=1;i<k;i++){
            curr.next = new LIstNode(arr[i]);
            curr = curr.next;
        }
        LIstNode dummy = new LIstNode(arr[0]);
        dummy.next= dummy;
        LIstNode prev = dummy;
        while(true){
            LIstNode check  =  prev;
            for(int i=0;i<k && check!=null;i++){
                if(check==null) break;
            }

            LIstNode start = prev.next,next = start.next;
            for(int i=1;i<k;i++){
                start.next = next.next;
                next.next = prev.next;
                prev.next = next;
                next = start.next;
            }
            prev=start;
        }
    }

/*
    public static LIstNode reverselist(LIstNode head,int k){
        if(head==null || k<=1) return head;
        LIstNode dummy = new LIstNode(0);
        dummy.next = head;

        LIstNode prev = dummy;
        while (true){
            LIstNode kth = prev;
            for(int i=1;i<k;i++){
                kth = kth.next;
                if(kth==null) break;

                LIstNode groupNode = prev.next;
                LIstNode currGroupeNode = kth.next;


                LIstNode prevNode = groupNode;
                LIstNode currNode = currGroupeNode;

                while (currNode!=null){
                    LIstNode temp = currNode.next;
                    currNode.next = prevNode;
                }
            }
        }

    }
*/
}
