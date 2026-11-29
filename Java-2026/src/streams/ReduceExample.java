package streams;

import java.util.Arrays;
import java.util.List;

/*
    Reduce: To one element
 */
public class ReduceExample {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);  //List.of ?

        System.out.println("Reduce an element from the list");
        final Integer sum = list.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println(sum);

    }
}
