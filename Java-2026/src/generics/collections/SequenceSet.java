package generics.collections;

import java.util.LinkedHashSet;

/**
 * Java 21
 */
public class SequenceSet {
    public  static void main(String[] args) {
        LinkedHashSet set = new LinkedHashSet();

        set.add(1);
        set.add(2);
        set.add(3);
        set.addFirst(0);
        set.addLast(4);

        System.out.println( set.getFirst());
        System.out.println( set.getLast());

        System.out.println(set.reversed());
    }
}
