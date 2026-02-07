//.Implement java program to obtain the reference to the current thread (the main thread , in this case) 

public class problem1 {
    public static void main(String[] args) {
        // Get the reference to the current thread
        Thread t = Thread.currentThread();

        // Display details of the current thread
        System.out.println("Current thread: " + t);

        // You can also display individual details
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread ID: " + t.getId());
        System.out.println("Thread Priority: " + t.getPriority());
        System.out.println("Thread State: " + t.getState());

        //to update priority
        t.setPriority(Thread.MAX_PRIORITY);
       System.out.println("Updated Priority: " + t.getPriority());
    }
}
