package Practice;

class PriorityThread extends Thread {

    // Constructor to set thread name
    PriorityThread(String name) {
        super(name);
    }

    public void run() {
        System.out.println(getName() + " with priority " + getPriority() + " is running.");
        try {
            // Simulate some work with sleep
            for (int i = 0; i < 5; i++) {
                System.out.println(getName() + " is executing step " + i);
                Thread.sleep(500); // Sleep for half a second
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " was interrupted.");
        }
        System.out.println(getName() + " has finished execution.");
    }
}

public class pta5 {
    public static void main(String[] args) {

        // Create 5 threads with different priorities
        PriorityThread thread1 = new PriorityThread("Thread 1");
        PriorityThread thread2 = new PriorityThread("Thread 2");
        PriorityThread thread3 = new PriorityThread("Thread 3");
        PriorityThread thread4 = new PriorityThread("Thread 4");
        PriorityThread thread5 = new PriorityThread("Thread 5");

        // Set different priorities for each thread
        thread1.setPriority(Thread.MIN_PRIORITY); // Priority 1
        thread2.setPriority(3);                   // Priority 3
        thread3.setPriority(Thread.NORM_PRIORITY); // Priority 5 (default)
        thread4.setPriority(7);                   // Priority 7
        thread5.setPriority(Thread.MAX_PRIORITY); // Priority 10

        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }
}
