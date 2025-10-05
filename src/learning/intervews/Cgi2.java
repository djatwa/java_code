package learning.intervews;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Cgi2 {
    public static void main(String[] args) {
        String input = "successes";
        Optional<Map.Entry<Character,Long>> result = input.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,
                Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue());
        result.ifPresent(entry->System.out.println(entry.getKey()));
    }

    //select empname from employee where esalary < (select max(sal) fro employee) --order by salary DESC  limit 1 offset 1
}
