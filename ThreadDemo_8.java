class TotalMarks extends Thread {
    int[] marks;

    TotalMarks(int[] marks) {
        this.marks = marks;
    }

    public void run() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        System.out.println("Total Marks = " + sum);
    }
}

class SumOfSquares extends Thread {
    int[] marks;

    SumOfSquares(int[] marks) {
        this.marks = marks;
    }

    public void run() {
        int sum = 0;
        for (int m : marks) {
            sum += (m * m);
        }
        System.out.println("Sum of Squares = " + sum);
    }
}

class SumOfCubes extends Thread {
    int[] marks;

    SumOfCubes(int[] marks) {
        this.marks = marks;
    }

    public void run() {
        int sum = 0;
        for (int m : marks) {
            sum += (m * m * m);
        }
        System.out.println("Sum of Cubes = " + sum);
    }
}

public class ThreadDemo_8 {
    public static void main(String[] args) {

        int[] marks = {80, 75, 90, 85, 88};  // Example marks for 5 subjects

        TotalMarks t1 = new TotalMarks(marks);
        SumOfSquares t2 = new SumOfSquares(marks);
        SumOfCubes t3 = new SumOfCubes(marks);

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

        // Check running status using isAlive()
        System.out.println("Thread 1 alive? " + t1.isAlive());
        System.out.println("Thread 2 alive? " + t2.isAlive());
        System.out.println("Thread 3 alive? " + t3.isAlive());
    }
}
