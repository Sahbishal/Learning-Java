package Practice;

public class prac3 {
    public static void main(String[] args) {
        // Anonymous function to add two numbers
        java.util.function.BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        int sum = add.apply(5, 3);
        System.out.println("Sum: " + sum);

        // Anonymous function to multiply two numbers
        java.util.function.BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        int result = multiply.apply(4, 6);
        System.out.println("Product: " + result);
    }
}
