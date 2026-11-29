package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/*
   Sorted  - Sort an elements in ascending order
 */

public class SortedExample {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5 , 3 , 1 , 4 , 2);

        System.out.println(" Sort an Elements by Ascending Order");
        numbers.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println();

        System.out.println(" Sort an Elements by Descending Order");
        numbers.stream()
                .sorted(Comparator.reverseOrder()) //(a, b) -> b.compareTo(a)
                .forEach(System.out::println);

        System.out.println();

        System.out.println(" Sort based on size of word");
        List<String> words = Arrays.asList("apple", "banana", "kiwi", "cherry");

        List<String> sortedWordsByLength = words.stream()
                .sorted(Comparator.comparingInt(String::length)) //.reversed()
                .toList();

        sortedWordsByLength.forEach(System.out::println);

        //System.out.println(sortedWordsByLength);

    }
}
