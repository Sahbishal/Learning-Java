package Practice;

import java.util.Random;

public class pc {

    // Method to fill an array with random numbers within a specified range
    public static int[] fillArray(int size, int min, int max) {
        Random rand = new Random();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = rand.nextInt((max - min) + 1) + min;
        }

        return numbers;
    }

    // Method to find the largest number in an integer array
    public static int findLargest(int[] numbers) {
        int largest = numbers[0];

        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        // Specify the size and range for the array
        int size = 10;  // For example, an array of size 10
        int min = 1;    // Minimum value in the range
        int max = 100;  // Maximum value in the range

        // Fill the array with random numbers
        int[] numbers = fillArray(size, min, max);

        // Display the filled array
        System.out.println("Array elements: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();

        // Find and display the largest number
        int largest = findLargest(numbers);
        System.out.println("The largest number is: " + largest);
    }
}
