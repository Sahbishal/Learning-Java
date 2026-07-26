package Practice;
// Abstract class Animal with an abstract method makeSound()
abstract class Animal {
    // Abstract method to be implemented by subclasses
    public abstract void makeSound();
}

// Mammal class inheriting from Animal and overriding makeSound()
class Mammal extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Mammal sound: Woof Woof!");
    }
}

// Bird class inheriting from Animal and overriding makeSound()
class Bird extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Bird sound: Tweet Tweet!");
    }
}

// Fish class inheriting from Animal and overriding makeSound()
class Fish extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Fish sound: Blub Blub!");
    }
}

public class pt4 {
    public static void main(String[] args) {
        // Creating an array of Animal objects
        Animal[] animals = new Animal[3];

        // Storing different types of animals in the array
        animals[0] = new Mammal();
        animals[1] = new Bird();
        animals[2] = new Fish();

        // Iterating through the array and calling the makeSound() method
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}

