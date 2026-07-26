package Practice;

 import java.util.Scanner;

public class prac1{
    public static void promptAndCalculateArea() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();
        double area = areaOfCircle(radius);
        System.out.println("The area of the circle is: " + area);
    }


    public static double areaOfCircle(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        promptAndCalculateArea();
}

}
