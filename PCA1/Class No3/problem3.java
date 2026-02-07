// Multi-level Inheritance Example

// Grandparent class
class Animal {
    Animal() {
        System.out.println("Animal constructor is called.");
    }

    void eat() {
        System.out.println("Animal is eating.");
    }
}

// Parent class
class Dog extends Animal {
    Dog() {
        System.out.println("Dog constructor is called.");
    }

    void bark() {
        System.out.println("Dog is barking.");
    }
}

// Child class
class Puppy extends Dog {
    Puppy() {
        System.out.println("Puppy constructor is called.");
    }

    void weep() {
        System.out.println("Puppy is weeping.");
    }
}

// Main class to run the program
public class problem3 {
    public static void main(String[] args) {
        // Create object of Puppy (child of Dog, grandchild of Animal)
        Puppy p = new Puppy();

        // Methods available through inheritance chain
        p.eat();   // from Animal
        p.bark();  // from Dog
        p.weep();  // from Puppy
    }
}
