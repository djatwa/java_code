package learning.interpractice;

import java.util.ArrayList;
import java.util.List;

public class SegregateIntStr {
    public static void main(String[] args) {
        List<Object> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add("Dinu");
        list.add("Jatwa");
        List<Integer> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        for(Object obj : list){
            if(obj instanceof Integer){
                list1.add((Integer) obj);
            }
            else {
                list2.add((String) obj);
            }
        }
        System.out.println(list1);
        System.out.println(list2);
    }
}
