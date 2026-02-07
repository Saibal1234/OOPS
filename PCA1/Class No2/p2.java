class p2 {
    int id;
    String name;

    // Constructor 1: No arguments
    p2() {
        id = 0;
        name = "Unknown";
    }

    // Constructor 2: One argument
    p2(int i) {
        id = i;
        name = "Unknown";
    }

    // Constructor 3: Two arguments
    p2(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        // No-argument constructor
        p2 s1 = new p2();

        // Constructor with one argument
        p2 s2 = new p2(101);

        // Constructor with two arguments
        p2 s3 = new p2(102, "Alice");

        s1.display();
        s2.display();
        s3.display();
    }
}
