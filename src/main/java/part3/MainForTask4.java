package part3;

import java.util.Arrays;
import java.util.List;

public class MainForTask4 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Hello", "world", "ball", "boolean");
        String result = words.stream()
                .filter(s -> s.startsWith("b"))
                .findFirst()
                .orElse("Don't have valid word");
        System.out.println(result);
    }
}
