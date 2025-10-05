package learning.intervews;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WellSky {
    public static void main(String[] args) {
        String s = "engineer";
        char[] ch = s.toCharArray();
        Map<Character, Long> result = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        // Arrays.stream(ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(result);
       // result.forEach((wors->count));
        // select * from student s join
       // departement as d on s.departement_id = d.department_id
        // where d.department_id = 123 and s.mark>60;
    }
}
