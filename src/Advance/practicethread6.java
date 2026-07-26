package Advance;
// sleep method demonstration
class Mythread1 extends Thread {
    public Mythread1(String name) {
        super(name);
    }

    public void run() {
        int i = 0;
        while (i < 10) { // Let's limit it to 10 iterations for demonstration
            System.out.println("   Thanks");
            try {
                Thread.sleep(455); // Sleeps for 455 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            i++;
        }
    }
}

class Mythread2 extends Thread {
    public Mythread2(String name) {
        super(name);
    }

    public void run() {
        while (true) {
            System.out.println("  Thank you");
            try {
                Thread.sleep(455); // Adding sleep to see clear alternating output
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class practicethread6 {
    public static void main(String[] args) {
        Mythread1 t1 = new Mythread1("Thread 1");
        Mythread2 t2 = new Mythread2("Thread 2");

        t1.start();
        t2.start(); // Start t2 without waiting for t1 to finish
    }
}
