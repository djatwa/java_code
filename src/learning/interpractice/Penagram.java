package learning.interpractice;

import java.util.*;
import java.util.stream.Collectors;

public class Penagram {
    public static void main(String[] args) {
        //String str = "ilovejavatechie";
        int y[] = {5,121,16,43,19,8};
        System.out.println(Arrays.stream(y).boxed().map(i->i+ "").filter(j->j.startsWith("1")).collect(Collectors.toList()));
        //String s=Arrays.stream(y).reduce((w1,w2)->w1.length()>w2.length()?w1:w2).get();
        List<String> list  = Arrays.stream(y).boxed().map(e->e+
                "").filter(i->i.startsWith("1")).collect(Collectors.toList());
        System.out.println(list);
    }
}
