// Demonstrating constructor calls in single-level inheritance

// Parent class
class Animal {
    Animal() {
        System.out.println("Animal constructor is called.");
    }
}

// Child class
class Dog extends Animal {
    Dog() {
        // super() is automatically called here (even if not written),
        // so Animal's constructor runs before Dog's constructor.
        System.out.println("Dog constructor is called.");
    }
}

// Main class
public class problem2 {
    public static void main(String[] args) {
        // Create object of Dog
        Dog d = new Dog();
    }
}
