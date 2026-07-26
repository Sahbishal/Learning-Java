package Practice;

class Printer {
    // Shared printer resource
    private int currentJobId = 1; // To ensure jobs are printed in order

    // Method to print a job
    public synchronized void printJob(int jobId) {
        while (jobId != currentJobId) {
            try {
                // Wait until it's this job's turn
                wait();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e);
            }
        }

        // Print the job
        System.out.println("Printing job " + jobId);

        // Update the current job ID to the next one
        currentJobId++;

        // Notify all waiting threads
        notifyAll();
    }
}

class JobThread extends Thread {
    private int jobId;
    private Printer printer;

    public JobThread(int jobId, Printer printer) {
        this.jobId = jobId;
        this.printer = printer;
    }

    public void run() {
        printer.printJob(jobId); // Send the job to the printer
    }
}

public class pta3 {
    public static void main(String[] args) {
        Printer printer = new Printer(); // Shared Printer object

        // Creating multiple jobs to print in order
        JobThread job1 = new JobThread(1, printer);
        JobThread job2 = new JobThread(2, printer);
        JobThread job3 = new JobThread(3, printer);

        // Starting the job threads
        job3.start(); // Intentionally starting out of order to test synchronization
        job1.start();
        job2.start();
    }
}
