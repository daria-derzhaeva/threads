package part4;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainForTaskOne {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Bob", "John", "David", "Bella", "Denis");
        Map<String, List<String>> grouped = names.stream()
                .collect(Collectors.groupingBy(s -> s.substring(0, 1)));
        System.out.println(grouped);
    }
}
