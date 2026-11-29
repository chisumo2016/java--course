package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
   Skip : Skip the first n elements
 */
public class SkipExample {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);


        final List<Integer>  listAfterSkip = numbers.stream()
                .skip(2)
                .collect(Collectors.toList());

        System.out.println("List after skipping first 2 elements: ");
        System.out.println(listAfterSkip);
    }
}
