package learning;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Intech {
    public static void main(String[] args) {
        String str = "java code in java 8";
        List<String> words = Arrays.asList(str.toLowerCase().split("\\s+"));
        Map<String, Long> count = words.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        count.entrySet().stream().filter(entry->entry.getValue()>1).
                forEach(entry-> System.out.println(entry.getKey())
                );
       /* room
                roomid->room_num-->type->-->price->floor
                        room_booking-->book_id,roomid->date->customer_name->is_occuuped

                                select * from room as r
                                where r.roomid not in(
                                        select b.roomid from room_booking as b
                where not(
                b.start_date < '2025-06-20'
                or b.end_date > '2025-06-25')
                )*/





    }
}
