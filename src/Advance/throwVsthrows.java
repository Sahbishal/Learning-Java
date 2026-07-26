package Advance;
class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

public class throwVsthrows {
    public static void main(String[] args) {
        try {
            // Example of using 'throw' to throw a custom exception
            throwCustomException();
        } catch (CustomException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }

        try {
            // Example of using 'throws' in method declaration
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught arithmetic exception: " + e.getMessage());
        }
    }

    // Method that throws a custom exception
    public static void throwCustomException() throws CustomException {
        throw new CustomException("This is a custom exception.");
    }

    // Method that declares it might throw an exception
    public static int divide(int a, int b) throws ArithmeticException {
        return a / b;
    }
}
