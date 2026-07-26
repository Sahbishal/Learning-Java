package Practice;

class CustomThread extends Thread {

    CustomThread(String name) {
        super(name); // Set the initial name of the thread
    }

    public void run() {
        try {
            System.out.println("Thread " + getName() + " is going to sleep for 5 seconds.");
            Thread.sleep(5000); // Sleep for 5 seconds
            System.out.println("Thread " + getName() + " has woken up.");

            // Changing the thread name after sleep
            setName("NewThreadName");
            System.out.println("Thread name changed to: " + getName());
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e);
        }
    }
}

public class pta2 {
    public static void main(String[] args) {
        CustomThread thread = new CustomThread("InitialThreadName");
        thread.start(); // Start the thread
    }
}
