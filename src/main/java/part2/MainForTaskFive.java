package part2;

import java.util.Arrays;
import java.util.List;

public class MainForTaskFive {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("cat", "cat", "dog", "sun", "java");
        String result = words.stream()
                .filter(s -> s.startsWith("c"))
                .findFirst()
                .orElse("Don't have valid word");
        System.out.println(result);
    }
}
