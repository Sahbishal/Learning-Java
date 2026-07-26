//Create an abstract class Shape with abstract methods calculateArea() and
//calculatePerimeter(). Create subclasses Circle, Rectangle, and Triangle that inherit from
//Shape and implement the abstract methods accordingly.
package Practice;
abstract class Shape{
    abstract double  calculateArea();
    abstract double calculatePerimeter();
}

class Circle extends Shape{
   private double radius;
    Circle(double radius) {
        this.radius = radius;
    }
        double calculateArea () {
        return Math.PI*radius*radius;
    }
    double calculatePerimeter(){
        return 2*Math.PI*radius;
    }
}
class Rectangle extends Shape{
    private double length,width;
    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }
    double calculateArea(){
        return length*width;
    }
    double calculatePerimeter(){
        return 2*(length+width);
    }
}

class Triangle extends Shape{
    private double A,B,C;
    Triangle (double A, double B,double C){
        this.A=A;
        this.B=B;
        this.C=C;
    }
     double calculateArea(){
         double s = (A + B + C) / 2;
         return Math.sqrt(s * (s - A) * (s - B) * (s - C));

    }

    @Override
    double calculatePerimeter() {
        return A+B+C;
    }
}
public class pt2 {
    public static void main(String[] args) {
        // Create objects of each subclass with appropriate dimensions
        Shape cir = new Circle(5);
        Shape rec = new Rectangle(4, 6);
        Shape tri = new Triangle(3, 4, 5);
        cir.calculateArea();

        System.out.println("Circle Area: " + cir.calculateArea());
        System.out.println("Circle Perimeter: " + cir.calculatePerimeter());

        System.out.println("Rectangle Area: " + rec.calculateArea());
        System.out.println("Rectangle Perimeter: " + rec.calculatePerimeter());

        System.out.println("Triangle Area: " + tri.calculateArea());
        System.out.println("Triangle Perimeter: " + tri.calculatePerimeter());
    }
}



