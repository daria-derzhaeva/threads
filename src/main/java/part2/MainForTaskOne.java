package part2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MainForTaskOne {
    public static void main(String[] args) {
    List <String> words = Arrays.asList("Hello", "World", "java", "collectors", "strings");
    List<String> filtered = words.stream()
            .filter(s -> s.length() > 5)
            .collect(Collectors.toList());
        System.out.println(filtered);

    }
}
