package part2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MainForTaskTwo {
    public static void main(String[] args) {
    List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10, 15, 20);
    List<Integer> divisibleBy5 = numbers.stream()
            .filter(n -> n % 5 == 0)
            .collect(Collectors.toList());
        System.out.println(divisibleBy5);
    }
}
