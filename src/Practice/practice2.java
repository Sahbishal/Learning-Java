import java.util.Scanner;

public class practice2 {

    // Method to get input array from the user
    public static int[] getInputArray() {
        Scanner scanner = new Scanner(System.in);

        // Prompt user to enter the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        // Populate the array with user-entered values
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        return numbers;
    }

    // Method to calculate the average of an integer array
    public static double calculateAverage(int[] numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return (double) sum / numbers.length;
    }

    public static void main(String[] args) {
        // Get input array from the user
        int[] numbers = getInputArray();

        // Calculate and display the average
        double average = calculateAverage(numbers);
        System.out.println("The average is: " + average);
    }
}
