package dev.mishraj.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * You can directly call stream() function on a Collection interface implementation to get a stream
 *
 * such as List, Sets, Queues, but not Map -> since Map is not a collection -> its a separate datastructure hierarchy parallel to Collection
 */
public class ListStream {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5);

        Stream<Integer> integerStreamFromCollection = list.stream();

        integerStreamFromCollection.forEach(System.out::print);
    }
}
