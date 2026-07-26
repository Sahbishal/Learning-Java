package Practice;

// Base class Vehicle
class Vehicle {
    private String make;
    private String model;
    private int year;
    private int numWheels;

    // Constructor
    public Vehicle(String make, String model, int year, int numWheels) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.numWheels = numWheels;
    }

    // Getters
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getNumWheels() {
        return numWheels;
    }
}

// Class for engine attributes
class Engine {
    private String type;
    private int horsepower;
    private String fuelType;

    // Constructor
    public Engine(String type, int horsepower, String fuelType) {
        this.type = type;
        this.horsepower = horsepower;
        this.fuelType = fuelType;
    }

    // Getters
    public String getType() {
        return type;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public String getFuelType() {
        return fuelType;
    }
}

// Derived class Car
class Car extends Vehicle {
    private String carSpecificAttribute;

    public Car(String make, String model, int year, int numWheels, String carSpecificAttribute) {
        super(make, model, year, numWheels);
        this.carSpecificAttribute = carSpecificAttribute;
    }

    // Additional methods specific to Car (omitted for brevity)
}

// Derived class Truck
class Truck extends Vehicle {
    private String truckSpecificAttribute;

    public Truck(String make, String model, int year, int numWheels, String truckSpecificAttribute) {
        super(make, model, year, numWheels);
        this.truckSpecificAttribute = truckSpecificAttribute;
    }

    // Additional methods specific to Truck (omitted for brevity)
}

// Derived class Motorcycle
class Motorcycle extends Vehicle {
    private String motorcycleSpecificAttribute;

    public Motorcycle(String make, String model, int year, int numWheels, String motorcycleSpecificAttribute) {
        super(make, model, year, numWheels);
        this.motorcycleSpecificAttribute = motorcycleSpecificAttribute;
    }

    // Additional methods specific to Motorcycle (omitted for brevity)
}

public class pt6 { // Corrected class name to PascalCase
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Camry", 2022, 4, "Sedan");
        Truck myTruck = new Truck("Ford", "F-150", 2021, 4, "Pickup");
        Motorcycle myMotorcycle = new Motorcycle("Harley-Davidson", "Sportster", 2020, 2, "Cruiser");

        // Using getters to access attributes
        System.out.println("Car make: " + myCar.getMake());
        System.out.println("Truck model: " + myTruck.getModel());
        System.out.println("Motorcycle year: " + myMotorcycle.getYear());
    }
}
