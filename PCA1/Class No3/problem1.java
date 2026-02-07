// Single Level Inheritance Example

// Parent (base) class
class Animal {
    String name;   // Common property

    // Constructor for Animal
    Animal(String name) {
        this.name = name;
    }

    // Parent method
    void eat() {
        System.out.println(name + " is eating.");
    }
}

// Child (derived) class
class Dog extends Animal {
    // Constructor for Dog
    Dog(String name) {
        super(name); // Calls the constructor of Animal
    }

    // Child method
    void bark() {
        System.out.println(name + " says: Woof Woof!");
    }
}

// Main class to run the program
public class problem1 {
    public static void main(String[] args) {
        // Create object of child class
        Dog d = new Dog("Bruno");

        // Call parent class method
        d.eat();

        // Call child class method
        d.bark();
    }
}
