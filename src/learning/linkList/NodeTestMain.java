package learning.linkList;

public class NodeTestMain {
    public static void main(String[] args) {
        NodeTest first = new NodeTest();
        NodeTest second = new NodeTest();
        first.addNodeLast(1);
        first.addNodeLast(3);
        first.addNodeLast(9);

        second.addNodeLast(1);
        second.addNodeLast(2);
        second.addNodeLast(9);
        second.addNodeLast(14);
        NodeTest finalAns = NodeTest.merge(first,second);
        //first.findCycleListFlag();
        //finalAns.display();
    }

}
