package Practice;

// Base class Animal
class Animal1 {
    // Attributes
    protected String name;
    protected String sound;
    protected int numLegs;

    // Constructor
    public Animal1(String name, String sound, int numLegs) { // Corrected constructor name
        this.name = name;
        this.sound = sound;
        this.numLegs = numLegs;
    }

    // Method to make sound
    public void makeSound() {
        System.out.println(name + " makes a sound: " + sound);
    }

    // Method to walk
    public void walk() {
        System.out.println(name + " walks on " + numLegs + " legs.");
    }
}

// Derived class Dog
class Dog extends Animal1 {
    // Constructor
    public Dog() {
        super("Dog", "barks", 4);
    }

    // Overriding makeSound() method
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof Woof!");
    }

    // Overriding walk() method
    @Override
    public void walk() {
        System.out.println("Dog walks energetically on 4 legs.");
    }
}

// Derived class Cat
class Cat extends Animal1 {
    // Constructor
    public Cat() {
        super("Cat", "meows", 4);
    }

    // Overriding makeSound() method
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow Meow!");
    }

    // Overriding walk() method
    @Override
    public void walk() {
        System.out.println("Cat walks gracefully on 4 legs.");
    }
}

// Derived class Bird
class Bird1 extends Animal1 { // If not necessary, consider renaming to Bird
    // Constructor
    public Bird1() {
        super("Bird", "chirps", 2);
    }

    // Overriding makeSound() method
    @Override
    public void makeSound() {
        System.out.println("Bird chirps: Tweet Tweet!");
    }

    // Overriding walk() method
    @Override
    public void walk() {
        System.out.println("Bird hops on 2 legs.");
    }

    // Additional method for Bird to fly
    public void fly() {
        System.out.println("Bird flies in the sky.");
    }
}

public class pt5 { // Corrected class name to PascalCase
    public static void main(String[] args) {
        // Creating objects of derived classes
        Animal1 dog = new Dog();
        Animal1 cat = new Cat();
        Animal1 bird = new Bird1();

        // Demonstrating behavior of Dog
        dog.makeSound();
        dog.walk();

        // Demonstrating behavior of Cat
        cat.makeSound();
        cat.walk();

        // Demonstrating behavior of Bird
        bird.makeSound();
        bird.walk();

        // Typecasting to access the specific method fly() of Bird
        if (bird instanceof Bird1) {
            ((Bird1) bird).fly();
        }
    }
}
