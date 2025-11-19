// Thread 1: Computes squares (1 to 10)
class SquareThread implements Runnable {
    public void run() {
        System.out.println("Square Thread Started...");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square of " + i + " = " + (i * i));
        }
        System.out.println("Square Thread Ended.\n");
    }
}

// Thread 2: Computes cubes (1 to 10)
class CubeThread implements Runnable {
    public void run() {
        System.out.println("Cube Thread Started...");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Cube of " + i + " = " + (i * i * i));
        }
        System.out.println("Cube Thread Ended.\n");
    }
}

public class ThreadPriorityDemo_3 {
    public static void main(String[] args) {

        // Runnable objects
        SquareThread sq = new SquareThread();
        CubeThread cb = new CubeThread();

        // Creating threads
        Thread t1 = new Thread(sq);
        Thread t2 = new Thread(cb);

        // Setting different priorities
        t1.setPriority(Thread.MIN_PRIORITY);   // lowest priority
        t2.setPriority(Thread.MAX_PRIORITY);   // highest priority

        // Starting threads
        t1.start();
        t2.start();

        // Displaying assigned priorities
        System.out.println("Square Thread Priority: " + t1.getPriority());
        System.out.println("Cube Thread Priority: " + t2.getPriority());
    }
}
