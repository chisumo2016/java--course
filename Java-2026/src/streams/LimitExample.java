package streams;

import java.util.Arrays;
import java.util.List;

/*
   Limit will work in Opposite of Skip
   List will limit the number of elements in the stream block the rest of element
 */
public class LimitExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream()
                .limit(2)
                .forEach(System.out::println);

        System.out.println("List after limiting first 2 elements: ");
    }
}
