package Practice;



import java.util.Random;

public class ThreadQ2 {
    public static void main(String[] args) {
        Random random = new Random();

        // Create three threads
        Thread generatorThread = new Thread(() -> {
            while (true) {
                int value = random.nextInt(100); // Generate a random integer (0-99)
                System.out.println("Generated: " + value);

                if (value % 2 == 0) {
                    SquareThread.square(value);
                } else {
                    CubeThread.cube(value);
                }

                try {
                    Thread.sleep(1000); // Wait for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Start the generator thread
        generatorThread.start();
    }
}

class SquareThread {
    public static void square(int value) {
        int square = value * value;
        System.out.println("Square: " + square);
    }
}

class   CubeThread {
    public static void cube(int value) {
        int cube = value * value * value;
        System.out.println("Cube: " + cube);
    }
}
