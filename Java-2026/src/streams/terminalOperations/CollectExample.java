package streams.terminalOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
   Collect will collect the elements in the stream into a collection
 */
public class CollectExample {
    public  static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> evenSquareList = list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * x)
                .collect(Collectors.toList());

        System.out.println("Even Square List: ");
        System.out.println(evenSquareList);

    }
}
