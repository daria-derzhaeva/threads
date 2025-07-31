package part3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MainForTask2 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int min = numbers.stream()
                .min(Comparator.naturalOrder())
                .orElseThrow(() -> new RuntimeException("Empty List"));
        System.out.println(min);
    }
}
