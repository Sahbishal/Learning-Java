package Practice;
import java.util.Arrays;
import java.util.Random;

public class practice1{
    public static void main(String[] args) {
        int numStudents = 30;
        int[] grades = new int[numStudents];
        Random rand = new Random();

        // Populate the array with random grades between 0 and 100
        for (int i = 0; i < numStudents; i++) {
            grades[i] = rand.nextInt(101);
        }

        // Calculate the average grade
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        double average = (double) sum / numStudents;

        // Find the highest and lowest grades
        int highest = grades[0];
        int lowest = grades[0];
        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
            if (grade < lowest) {
                lowest = grade;
            }
        }

        // Sort the grades in descending order
        Arrays.sort(grades);
        int[] sortedGrades = new int[numStudents];
        for (int i = 0; i < numStudents; i++) {
            sortedGrades[i] = grades[numStudents - 1 - i];
        }

        // Print the results
        System.out.println("Average grade: " + average);
        System.out.println("Highest grade: " + highest);
        System.out.println("Lowest grade: " + lowest);
        System.out.println("Top 5 grades: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(sortedGrades[i] + " ");
        }
        System.out.println();
    }
}




