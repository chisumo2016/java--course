package streams.terminalOperations;

import java.util.Arrays;
import java.util.List;

/*
    AnyMatch : Check if any element in a stream matches the given condition
 */
public class AnyMatchExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("EVEN NUMBERS");

        final  boolean b = numbers.stream()
                .anyMatch(number -> number % 2 == 0);

        System.out.println(b);

    }
}
