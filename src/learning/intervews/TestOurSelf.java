package learning.intervews;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestOurSelf {
    public static void main(String[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};
        int i=0;
        while (i< arr.length){
            int correct = arr[i]-1;
            if(arr[i]!=arr[correct]){
                int temp = arr[correct];
                arr[correct] = arr[i];
                arr[i] = temp;
            }
            else {
                i++;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int index =0;index< arr.length;index++){
            if(arr[index] != index+1){
                list.add(arr[index]);
            }
        }
        System.out.println(list);




//        List<Integer> list = Arrays.asList(1,2,3,5,6);
//        List<Integer> list1 = Arrays.asList(3,4,5);
//        List<Integer> res = new ArrayList<>();
//        for(int i=0;i<list.size();i++){
//            res.add(list.get(i));
//        }
//        for(int j=0;j<list1.size();j++){
//            if(!res.contains(list1.get(j))){
//                res.add(list1.get(j));
//            }
//        }
//        System.out.println(res);
       /* List<String> listStr = Arrays.asList("java","spring","cloud");
        System.out.println(listStr.stream().max((i,j)->Integer.compare(i.length(),j.length())).get());*/
        /*System.out.println(list.stream().distinct().
                sorted(Comparator.reverseOrder()).skip(1).findFirst().get());

        String str = "swiss";
        System.out.println(str.chars().mapToObj(i->(char)i).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()==1).map(key -> key.getKey()).findFirst().get());
        List<String> listStr = Arrays.asList("java","spring","cloud");
        System.out.println(listStr.stream().collect(Collectors.groupingBy(String::length)));
        System.out.println(listStr.stream().collect(Collectors.toMap(Function.identity(),String::length)));*/
        /*List<Integer> result1 = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()>1).map(
                        entry->entry.getKey()
                ).collect(Collectors.toList());
        System.out.println(result1);*/
        /*List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        System.out.println("odd number" + list.stream().filter(i->i%2==0).collect(Collectors.toList()));
        System.out.println("even number" + list.stream().filter(i->i%2!=0).collect(Collectors.toList()));*/
       /* Optional<String> opt = Optional.of("hello");
        System.out.println(opt.isEmpty());*/

    }

    private static int hetIndesis(int[] arr, int target, boolean flag) {
        int start = 0;
        int end = arr.length-1;
        int ans = -1;
        while (start<end){
            int mid = start+(end-start)/2;
            if(target>arr[mid]){
                start = mid+1;
            } else if (target<arr[mid]) {
                end =mid-1;
            }
            else {
                ans = mid;
                if(flag){
                    end = mid-1;
                }
                else {
                    start = mid+1;
                }
            }
        }
        return ans;
    }
}
