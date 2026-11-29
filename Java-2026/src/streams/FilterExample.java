package streams;

import java.util.Arrays;
import java.util.List;

/**
 *
   Filter: Filter elements inside a stream eg even no,
   Predicate: is the default functional interface used in filter method
   Filter as the GATE
 */
public class FilterExample {
    public static void main(String[] args) {

        List<Integer> number = Arrays.asList(1, 2, 3, 4, 5 , 6);

        System.out.println("Find the even number ");

        number.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);

        System.out.println("Find the odd number ");

        number.stream()
                .filter(n -> n % 2 != 0)
                .forEach(System.out::println);

        System.out.println("Find the number greater than 3 ");

        number.stream()
                .filter(n -> n > 3)
                .forEach(System.out::println);

        System.out.println("Find the number less than 3 ");

        number.stream()
                .filter(n -> n < 3)
                .forEach(System.out::println);
    }
}
