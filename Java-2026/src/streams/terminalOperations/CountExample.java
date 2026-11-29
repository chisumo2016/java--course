package streams.terminalOperations;

import java.util.Arrays;
import java.util.List;

/*
    Count : Count the number of elements in a stream
 */
public class CountExample {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("show how many element are inside the arrays");

        final long count = numbers.stream()
                .count();

        System.out.println(count);

    }
}
