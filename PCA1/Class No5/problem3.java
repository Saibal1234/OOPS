// Implement 2 threads with priority(MAX and MIN)

public class problem3 {
    public static void main(String[] args) {
        // Thread 1 with MAX_PRIORITY
        Thread t1 = new Thread() {
            public void run() {
                System.out.println("Thread 1 (MAX) is running");
            }
        };

        // Thread 2 with MIN_PRIORITY
        Thread t2 = new Thread() {
            public void run() {
                System.out.println("Thread 2 (MIN) is running");
            }
        };

        // Set thread priorities
        t1.setPriority(Thread.MAX_PRIORITY); // 10
        t2.setPriority(Thread.MIN_PRIORITY); // 1

        System.out.println("Thread 1 Priority: " + t1.getPriority());
        System.out.println("Thread 2 Priority: " + t2.getPriority());

        // Start threads
        t1.start();
        t2.start();
    }
}
