package dev.mishraj.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class WrappedObjectStreams {
    public static void main(String[] args) {
        Integer[] nums = new Integer[]{1,2,3,4,5};
        Stream<Integer> integerStream = Arrays.stream(nums);

        System.out.println("forEach operation: ");
        integerStream.forEach(System.out::println);


        Stream<Integer> newIntegerStream = Stream.of(nums);

        System.out.println("Multiplying each by 2");
        List<Integer> newList = newIntegerStream.map(n -> n * 2).toList();

        System.out.println(newList);

    }
}
