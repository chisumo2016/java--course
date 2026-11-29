package streams.parellelStream;

import java.util.Arrays;

import java.util.stream.LongStream;

/*
     Parell Threads
     Computationally Heavy Operation

     Calculate sum of Factorial of Each Element in Array
     complex
 */

public class FactorialParellelAndSequentialStreams {

    public static void main(String[] args) {

        long[] longArray = new long[20000];

        for (int i = 0; i < longArray.length; i++) {
            longArray[i] = i + 1;
        }

        // Calculate sum of factorial using Sequential Stream
        long startTime = System.currentTimeMillis();
        long sequentialSum = Arrays.stream(longArray)
                .map(FactorialParellelAndSequentialStreams::factorial)
                .sum();

        long endTime = System.currentTimeMillis();
        System.out.println("Sequential Sum of factorials: " + "" +  sequentialSum);
        System.out.println("Time Taken by Sequential Stream: " + (endTime - startTime) + " ms");


        //calculate sum of factorial using parallel Stream
        startTime = System.currentTimeMillis();
        long parallelSum = Arrays.stream(longArray)
                .parallel() //FASTER
                .map(FactorialParellelAndSequentialStreams::factorial)
                .sum();

        endTime = System.currentTimeMillis();
        System.out.println("Parallel Sum of factorials: " + "" +  parallelSum);
        System.out.println("Time Taken by Parallel Stream: " + (endTime - startTime) + " ms");

    }

    //Method to calculate factorial of a number
    private static long factorial(long number) {
        return LongStream.rangeClosed(1, number)
                .reduce(1, (a, b) -> a * b);
    }
}
