package Practice;

public class ThreadQ1 {

    public static void main(String[] args) {
        // Define a list of tasks (e.g., numbers to square)
        int[] tasks = { 2, 5, 8, 10 };

        // Process each task sequentially
        for (int task : tasks) {
            int squaredResult = square(task);
            generateReport(task, squaredResult);
        }
    }

    // Perform the calculation (square the number)
    private static int square(int number) {
        return number * number;
    }

    // Generate a report based on the squared result
    private static void generateReport(int originalNumber, int squaredResult) {
        System.out.println("Task: Square " + originalNumber);
        System.out.println("Result: " + squaredResult);
        System.out.println("Report: This is the squared value of " + originalNumber);
        System.out.println();
    }
}
