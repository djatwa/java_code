package learning.dsaPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeKList {
    public static void main(String[] args) {
        MergeTwoSortedList.ListNodes nodes = new MergeTwoSortedList.ListNodes(1);
        nodes.next = new MergeTwoSortedList.ListNodes(4);
        nodes.next.next = new MergeTwoSortedList.ListNodes(5);
        MergeTwoSortedList.ListNodes node2 = new MergeTwoSortedList.ListNodes(1);
        nodes.next = new MergeTwoSortedList.ListNodes(3);
        nodes.next.next = new MergeTwoSortedList.ListNodes(4);
        MergeTwoSortedList.ListNodes node3 = new MergeTwoSortedList.ListNodes(2);
        nodes.next = new MergeTwoSortedList.ListNodes(6);
        List<MergeTwoSortedList.ListNodes> list = new ArrayList<>();
        list.add(nodes);
        getsortedList(list);

    }
    public static MergeTwoSortedList.ListNodes getsortedList(List<MergeTwoSortedList.ListNodes> lists){
        MergeTwoSortedList.ListNodes nodes = new MergeTwoSortedList.ListNodes(0);
        MergeTwoSortedList.ListNodes temp = nodes;
        List<Integer> l = new ArrayList<>();
        for(MergeTwoSortedList.ListNodes list:lists){
            while (list!=null){
                l.add(list.val);
                list = list.next;
            }
        }
        Collections.sort(l);
        for(int val:l){
            temp.next = new MergeTwoSortedList.ListNodes(val);
            temp = temp.next;
        }
        return nodes.next;
    }

}
