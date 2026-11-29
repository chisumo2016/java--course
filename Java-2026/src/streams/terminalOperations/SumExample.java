package streams.terminalOperations;

import java.util.Arrays;
import java.util.List;

/*
        sum : Get the sum of all elements in a stream after performing the operation
 */
public class SumExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        final int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Perform sum of numbers inside the stream");
        System.out.println(sum);

    }
}
