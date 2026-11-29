package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
   Peak : Will not modify Data in STREAM
        It used to print an element in the stream
 */
public class PeekExample {
    public static void main(String[] args) {

        List<Integer> listOfIntegers = Arrays.asList(1, 2, 3, 4, 5, 6);

        final List<Integer>  squaredList = listOfIntegers.stream()
                .peek(System.out::println)
                .map(n -> n * n)
                .peek(System.out::println)
                .collect(Collectors.toList());
    }
}
