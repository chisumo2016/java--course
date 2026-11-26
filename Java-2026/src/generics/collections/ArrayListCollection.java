package generics.collections;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/*
    JAVA 17
*/
public class ArrayListCollection {

    public  static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);
        System.out.println(list.get(0));
        System.out.println(list.size()-1);
        System.out.println(list.get(list.size()-1));

        list.remove(list.size()-1);
        System.out.println();
        System.out.println("LinkedHashed");


        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);
        System.out.println(set);

        System.out.println(set.iterator().next());
        System.out.println();


        // JAVA 21
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(1);
        list2.add(1);
        list2.addFirst(0);
        list2.addLast(0);

        System.out.println(list2.getFirst());
        System.out.println(list2.getLast());
        System.out.println(list2.reversed());
    }
}
