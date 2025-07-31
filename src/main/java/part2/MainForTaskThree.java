package part2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MainForTaskThree {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "cat", "hello", "world");
        List<Integer> lenghts = words.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println(lenghts);
    }
}
