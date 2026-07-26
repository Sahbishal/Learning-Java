package OOPS;

//The word ‘polymorphism’ means ‘having many forms’.
//In simple words, we can define Java Polymorphism as the ability
// of a message to be displayed in more than one form.
class Animal {
    public void feature() {
        System.out.println("Features of animal");
    }
}

class Dog extends Animal {
    // Override the feature method in the Dog class
    public void feature() {
        System.out.println("Dog is domestic animal");
    }
}
class Lion extends Animal {
    // Override the feature method in the lion class
    public void feature() {
        System.out.println("lion is wild animal");
    }
    public void feature1(){
        System.out.println(" It is also called king of animal");
    }
}


class Cow extends Animal {
    // Override the feature method in the Cow class
    public void feature() {
        System.out.println("Cow is also  domestic animal");
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal lion = new Lion();
        Animal cow = new Cow();

        dog.feature();
        lion.feature();
        cow.feature();
       // lion.feature1();// It will throw an error because we cannot able to call its personal method
    }
}
