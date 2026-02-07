//Create and run at least 2 child threads by implementing the Runnable interface.

class MyTask implements Runnable {
    String name;

    MyTask(String name) {
        this.name = name;
    }

    public void run() {
        System.out.println(name + " is running");
    }
}

public class problem2 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyTask("Child Thread 1"));
        Thread t2 = new Thread(new MyTask("Child Thread 2"));

        t1.start();
        t2.start();

        System.out.println("Main Thread is running");
    }
}
