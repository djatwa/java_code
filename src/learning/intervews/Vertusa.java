package learning.intervews;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Vertusa {
    public static void main(String[] args) {
        String str = "gatHerIng Scrum mEEeting";
        str = str.toLowerCase();
        System.out.println(Arrays.stream(str.split(" ")).map(word->word.substring(0,1).toUpperCase()+word.substring(1))
                .collect(Collectors.joining(" ")));

    }
}
