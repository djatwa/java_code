package interview;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> extends LinkedHashMap {

    private final int capacity;

    public LRUCache(int capacity){
        super(capacity,0.75f);

        this.capacity  = capacity;
    }

//    @Override
//    public Object put(Object key, Object value) {
//
//        if(size()>= capacity && !containsKey(key)){
//            System.out.println("Rejected key "+key+"Value "+value);
//            return  null;
//        }
//       return super.put(key,value);
//       // return super.put(key, value);
//    }

    @Override
    protected boolean removeEldestEntry(Map.Entry eldest) {
       return size()>capacity;
    }

    public static void main(String[] args) {
        LRUCache<Integer,String> lruCache = new LRUCache<>(3);

        lruCache.put(1,"A");
        lruCache.put(2,"B");
        lruCache.put(3,"C");

        System.out.println(lruCache);

        lruCache.get(1);
        System.out.println(lruCache.get(1));
        lruCache.put(4,"D");
        System.out.println(lruCache);
        System.out.println(lruCache.get(4));
        System.out.println(lruCache);
        lruCache.get(2);
        lruCache.put(5,"E");
        System.out.println(lruCache);
    }
}
