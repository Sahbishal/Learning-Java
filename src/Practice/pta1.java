import java.util.Random;

// Thread to generate random numbers
class NumberGenerator extends Thread {
    public void run() {
        Random random = new Random();
        while (true) {
            int num = random.nextInt(100); // Generate random number between 0 and 99
            System.out.println("Generated Number: " + num);

            if (num % 2 == 0) {
                // If number is even, compute the square using SquareThread
                new SquareThread(num).start();
            } else {
                // If number is odd, compute the cube using CubeThread
                new CubeThread(num).start();
            }

            try {
                Thread.sleep(1000); // Pause for 1 second before generating the next number
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Thread to calculate the square of even numbers
class SquareThread extends Thread {
    private int number;

    SquareThread(int number) {
        this.number = number;
    }

    public void run() {
        int square = number * number;
        System.out.println("Square of " + number + " is: " + square);
    }
}

// Thread to calculate the cube of odd numbers
class CubeThread extends Thread {
    private int number;

    CubeThread(int number) {
        this.number = number;
    }

    public void run() {
        int cube = number * number * number;
        System.out.println("Cube of " + number + " is: " + cube);
    }
}

public class pta1 {
    public static void main(String[] args) {
        // Start the number generator thread
        new NumberGenerator().start();
    }
}
