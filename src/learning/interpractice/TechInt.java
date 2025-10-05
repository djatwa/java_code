package learning.interpractice;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TechInt {
    public static void main(String[] args) {
        String str = "goodfeloow";
        Map<Character, Long> response = str.chars().
                mapToObj(i-> (char)i).
                collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(response);
    }
}
