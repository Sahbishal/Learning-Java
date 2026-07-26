package Practice;

class SleepThread extends Thread {

    private long milliseconds;
    private int nanoseconds;

    // Constructor to initialize sleep time in milliseconds and nanoseconds
    SleepThread(long milliseconds, int nanoseconds) {
        this.milliseconds = milliseconds;
        this.nanoseconds = nanoseconds;
    }

    public void run() {
        try {
            System.out.println(getName() + " is going to sleep for " + milliseconds + " milliseconds and " + nanoseconds + " nanoseconds.");
            Thread.sleep(milliseconds, nanoseconds); // Sleep for the specified time
            System.out.println(getName() + " has woken up.");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e);
        }
    }
}

public class pta4 {  // Corrected class name
    public static void main(String[] args) {

        // Creating new threads with different sleep times (in nanoseconds)
        SleepThread thread1 = new SleepThread(0, 10);
        SleepThread thread2 = new SleepThread(0, 20);
        SleepThread thread3 = new SleepThread(0, 50);
        SleepThread thread4 = new SleepThread(0, 70);
        SleepThread thread5 = new SleepThread(0, 100);

        // Starting the threads
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }
}
