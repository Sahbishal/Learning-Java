//Create an abstract class Animal with abstract methods make Sound() and eat().
//Create subclasses Dog, Cat, and Bird that inherit from Animal and implement the abstract
//methods accordingly.
abstract class Animal {

    abstract void makeSound();


    abstract void eat();
}




class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks: Woof Woof!");
    }


    @Override
    void eat() {
        System.out.println("Dog eats bones.");
    }
}

class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat meows: Meow Meow!");
    }


    @Override
    void eat() {
        System.out.println("Cat eats fish.");
    }
}

class Bird extends Animal {

    @Override
    void makeSound() {
        System.out.println("Bird chirps: Tweet Tweet!");
    }


    @Override
    void eat() {
        System.out.println("Bird eats seeds.");
    }
}

public class pt1 {
    public static void main(String[] args) {
        // Create objects of each subclass
        Animal dog = new Dog();
        Animal cat = new Cat();
        Animal bird = new Bird();

        // Call the makeSound and eat methods for each animal
        dog.makeSound();
        dog.eat();

        cat.makeSound();
        cat.eat();

        bird.makeSound();
        bird.eat();
    }
}