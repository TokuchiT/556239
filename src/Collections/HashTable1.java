package Collections;

import java.util.Hashtable;

public class HashTable1 {
    public static void main(String[] args) {
        Hashtable<String, Integer> map = new Hashtable<>();
        map.put("AAAA", 4);
        map.put("A", 1);
        map.put("AA", 2);
        map.put("AAA", 3);
        map.put("AAAAA", 5);

        System.out.println(map);
        //map.put(null, 235);//nullpointerexception
        //map.put("a", null);//nullpointerexception
    }
}
