package part4;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MainForTaskThree {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
        double average = numbers.stream()
                .collect(Collectors.averagingInt(n -> n));
        System.out.println(average);
    }
}
