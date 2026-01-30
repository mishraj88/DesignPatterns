package dev.mishraj.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrimitiveStreams {
    public static void main(String[] args) {
        int[] primitiveNums = {1,2,4};
        IntStream primitiveIntStream = Arrays.stream(primitiveNums);

        boolean anyMatch = primitiveIntStream.sequential().anyMatch(n -> n % 2 == 1);

        System.out.println("does primitiveNums arrays has any odd number: "+anyMatch);

        System.out.println("one odd number: "+Arrays.stream(primitiveNums).filter(n -> n%2==1).findFirst());

        System.out.println("all even numbers: ");
        Arrays.stream(primitiveNums).filter(n -> n%2 == 0).forEach(System.out::println);
    }
}
