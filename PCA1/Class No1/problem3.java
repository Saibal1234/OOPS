// Save this file as StudentDemo.java


class Student {
    String name;
    int age;

    //constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display student details
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}


public class problem3 {
    public static void main(String[] args) {
        // Create objects of Student class
        Student s1 = new Student("Rahul", 20);
        Student s2 = new Student("Asha", 22);

        
        s1.display();
        s2.display();
    }
}
