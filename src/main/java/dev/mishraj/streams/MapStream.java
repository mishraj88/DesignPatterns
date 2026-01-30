package dev.mishraj.streams;

import java.sql.SQLOutput;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;

/**
 * Following code shows ways to get stream from a Map
 * Step -> convert it to a Collection implementation -> EntrySet
 * Step2 -> call stream() on entrySet
 */
public class MapStream {

    public static void main(String[] args) {
        Map<String, Integer> myCharacterCountMap = Map.of("A", 2, "B", 1, "C", 3);

        //sort the map in natural order of hashmap using Streams

        System.out.println("====natural order sort on values=====");
        List<Map.Entry<String, Integer>> collect = myCharacterCountMap.entrySet().stream()
                .sorted(Comparator.comparingInt(Map.Entry::getValue))
                .toList();

        collect.forEach(e -> System.out.println("key: "+e.getKey() + ", Value: "+e.getValue()));

        System.out.println("===== reverse value sort on values ====");
        myCharacterCountMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(e -> System.out.println("key: "+e.getKey() + ", Value: "+e.getValue()));

        System.out.println("====");
        myCharacterCountMap.entrySet().stream()
                .sorted(Comparator.comparing(Map.Entry::getValue)).forEach(System.out::println);

        System.out.println("=====");
        myCharacterCountMap.entrySet().stream()
        .sorted(Comparator.comparing((Map.Entry<String, Integer> e) -> e.getValue()).reversed())
                .forEach(System.out::println);

    }
}
