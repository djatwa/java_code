package learning.stringLogic;

import java.util.LinkedHashMap;
import java.util.Map;

public class CheckCharCount {
    public static void main(String[] args) {
        String str = "dineshjatwa";
        char [] ch = str.toCharArray();
        int size = str.length();
        int i=0;
        Map<Character,Integer> map = new LinkedHashMap<>();
        while (i!=size){
            if(map.containsKey(ch[i])==false){
                map.put(ch[i],1);
            }
            else {
                int value = map.get(ch[i]);
                int newVal = value + 1;
                map.put(ch[i], newVal);
            }
            i++;
        }
        for(Map.Entry<Character,Integer> m:map.entrySet()){
            if(m.getValue()==1){
                System.out.print(m.getKey());
            }
        }
    }
}
