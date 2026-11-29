package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
   Distinct  - Filter out duplicate elements
 */
public class DistinctExample {
    public static void main(String[] args) {

        List<Integer> listOfIntegers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        final List<Integer> squaredList = listOfIntegers.stream()
                .peek(System.out::println)
                .map(n -> n * n)
                .peek(System.out::println)
                .distinct()
                .collect(Collectors.toList());
    }
}
