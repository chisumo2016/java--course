package streams;

import java.util.Arrays;
import java.util.List;

/*
   Map: is used to transform the elements inside a stream eg uppercase, lowercase
   Transform the input element to another element
   Act as transformer
  */
public class MapExample {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("John", "Jane", "Jack", "Jill");

        System.out.println("To convert the names to uppercase");
        names.stream()
                .map(name -> name.toUpperCase()) //String::toUpperCase (method reference in java 8)
                .forEach(System.out::println);

    }
}
