package OOPS;

 class Car {
    private String model;
    private int year;
    private String color;

    public Car(String model, int year, String color) {
        this.model = model;
        this.year = year;
        this.color = color;
    }

    public void printDetails() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Color: " + color);
    }
}


public class practice2 {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", 2020, "red");
        Car car2 = new Car("Honda", 2022, "blue");

        System.out.println("Car1 information:");
        car1.printDetails();

        System.out.println("Car2 information:");
        car2.printDetails();
    }
}
