package streams.terminalOperations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
/*
    Min
    Max
 */
public class MinMaxExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        final Optional<Integer> min =
                numbers.stream().min(Comparator.naturalOrder());

        System.out.println("Find the Min Order");
        System.out.println(min.get());

        final Optional<Integer> max =
                numbers.stream().max(Comparator.naturalOrder());

        System.out.println();
        System.out.println("Find the Max Order");
        System.out.println(max.get());
    }
}
