package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * How  to convert Arrays to streams
  Convert input data (primitive and object) arrays to streams
 */

public class ConvertToStreams {
    public static void main(String[] args) {
        /*primitive Array*/
        int[] primitiveArray = {1, 2, 3, 4, 5};

        /*Object Arrays*/
        Integer[] objectArray = {1, 2, 3, 4, 5};

        System.out.println("primitive Array");
        final IntStream intStream = Arrays.stream(primitiveArray);
        intStream.forEach(System.out::println);
        System.out.println();

        System.out.println("Object Arrays");
        final Stream<Integer> integerStream = Stream.of(objectArray);
        integerStream.forEach(System.out::println);
        System.out.println();

        System.out.println("List of collection");
        List<Integer> integerList = Arrays.asList(1, 2, 3, 4, 5);
        integerList.stream().forEach(System.out::println);

    }
}
