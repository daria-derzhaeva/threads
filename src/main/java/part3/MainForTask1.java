package part3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MainForTask1 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int max = numbers.stream()
                .max(Comparator.naturalOrder())
                .orElseThrow(() -> new RuntimeException("Empty list"));
        System.out.println(max);
    }
}
