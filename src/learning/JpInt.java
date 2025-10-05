package learning;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JpInt {
    public static void main(String[] args) {
        Integer[] arr1 = {1,2,3};
        Integer[] arr2 = {3,4,5};
        Integer[] arr3 = {5,6,7};

        List<Integer> res = Stream.of(arr1,arr2,arr3).flatMap(Arrays::stream).distinct().collect(Collectors.toList());
        System.out.println(res);


        //employee.stream().filter(i->s.getSlara>10000 && s.gerCity.equals("india")).collect(Collectors.toList());

       // select c.cname,count(*) as total employee from  employee as e join city as c on
       // e.cid = c.cid
        //where e.salary >1000 and c.city = "india" group by c.cityname



    }
}
