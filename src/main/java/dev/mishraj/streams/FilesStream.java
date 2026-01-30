package dev.mishraj.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.Stream;

public class FilesStream {
    public static void main(String[] args) throws IOException {
        try(
        Stream<String> fileStreams = Files.lines(Paths.get("src/main/resources/abc.txt"))){
         //fileStreams.forEach(System.out::println);
            Stream<String[]> stream = fileStreams.map(lines -> lines.split("\\s+"));
            Stream<String> stringStream = stream.flatMap(arrays -> Arrays.stream(arrays));
            long count = stringStream.map(string -> string.replaceAll("[^a-zA-Z]", ""))
                    .filter(words -> words.equalsIgnoreCase("Java"))
                    .count();

            System.out.println("count of Java in abc.txt: "+count);

        };
    }
}
