package Advance;

public class Finallyblock {


    public static int greet() {
        try {
            int a = 50;
            int b = 10;
            int c = a / b;
            return c;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            // Finally block executes regardless of exception occurrence
            System.out.println("Cleaning up resources... This is the end of the function");
        }
        return 0;  // Returns 0 if an exception was caught
    }

    public static void main(String[] args) {
        int c = greet();
        System.out.println(c);
    }
}
