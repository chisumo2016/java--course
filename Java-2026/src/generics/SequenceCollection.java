package generics;
/**
 *  JAVA 21
 */

import java.util.ArrayList;

public class SequenceCollection {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.addFirst(0);
        list.addLast(2);

        System.out.println(list.getFirst());
        System.out.println();
        System.out.println(list.getLast());
        System.out.println(list.reversed());
    }
}
