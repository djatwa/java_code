package learning;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CapInterview {
    public static void main(String[] args) {
        String s1 = "hello";

        /*String result = IntStream.range(0,s1.length()).mapToObj(i-> i == 0? String.valueOf(s1.charAt(1)): i==1 ?String.valueOf(s1.charAt(0)))
                .collect(Collectors.joining());
        System.out.println(result);*/
    }
}

