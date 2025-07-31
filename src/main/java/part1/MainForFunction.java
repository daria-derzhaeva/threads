package part1;

import java.util.function.Function;

public class MainForFunction {
    public static void main(String[] args) {
        Function<String, Integer> stringLenght = s -> s.length();
        System.out.println(stringLenght.apply("Welcome"));
    }
}
