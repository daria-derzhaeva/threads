package part1;

import java.util.function.Consumer;

public class MainForConsumer {
    public static void main(String[] args) {
        Consumer<String> printer = s -> System.out.println(s);
        printer.accept("Welcome");
    }
}
