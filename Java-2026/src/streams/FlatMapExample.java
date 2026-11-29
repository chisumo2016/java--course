package streams;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.List;

/*
   List of List
   assume its complex data
   We will get 3 lists
 */

public class FlatMapExample {
    public static void main(String[] args) {

        List<List<String>> listOfLists = Arrays.asList(   //List.of
               Arrays.asList("a" , "b") ,
               Arrays.asList("c" , "d") ,
               Arrays.asList("e" , "f")
        );
        System.out.println("Get  6 ELEMENTS ");

        listOfLists.stream()
                .flatMap(Collection::stream)  //list -> list.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
