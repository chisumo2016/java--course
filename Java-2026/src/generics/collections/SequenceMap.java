package generics.collections;

import java.util.LinkedHashMap;
import java.util.SequencedMap;

/**
   collection in Java 21
        SequencedCollections  - List
        SequenceSet - LinkedHashSet
        SequenceMap - LinkedHashMap
 */

public class SequenceMap {
    public static  void main(String[] args) {

        LinkedHashMap map = new LinkedHashMap();

        map.put(1, 1);
        map.put(2, 2);
        map.put(3, 3);
        map.put(4, 4);

        System.out.println(map.firstEntry());
        System.out.println(map.lastEntry());
        System.out.println(map.reversed());

        System.out.println(map.sequencedKeySet());
        System.out.println(map.sequencedValues());
        System.out.println(map.sequencedEntrySet());

        System.out.println();

        SequencedMap<Integer, String> map1 = new LinkedHashMap<>();
        map1.put(1, "Apple");
        map1.put(2, "Banana");
        map1.put(3, "Cherry");

        System.out.println("First Entry: " + map1.firstEntry());
        System.out.println("Last Entry: " + map1.lastEntry());

        System.out.println("Reversed Map:");
        map1.reversed().forEach((k, v) -> System.out.println(k + " => " + v));


    }
}
