package part1;

public class MainForMathOperations {
    public static void main(String[] args) {
        MathOperation addition = (a, b) -> a + b;
        MathOperation substraction = (a, b) -> a - b;
        MathOperation multiplication = (a, b) -> a * b;
        MathOperation division = (a, b) -> b!= 0 ? a / b : 0;

        System.out.println(addition.operate(1, 5));
        System.out.println(substraction.operate(9, 6));
        System.out.println(multiplication.operate(2, 4));
        System.out.println(division.operate(8, 2));
        System.out.println(division.operate(8, 0));

    }
}
