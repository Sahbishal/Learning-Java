package Practice;





class Rectangle1 {
    // Private instance variables
    private double length;
    private double width;

    // Constructor to initialize the rectangle with specific length and width
    public Rectangle1(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Getter for length
    public double getLength() {
        return length;
    }

    // Setter for length
    public void setLength(double length) {
        if (length > 0) { // Optional: add validation to ensure length is positive
            this.length = length;
        } else {
            System.out.println("Length must be positive.");
        }
    }

    // Getter for width
    public double getWidth() {
        return width;
    }

    // Setter for width
    public void setWidth(double width) {
        if (width > 0) { // Optional: add validation to ensure width is positive
            this.width = width;
        } else {
            System.out.println("Width must be positive.");
        }
    }

    // Method to calculate the area of the rectangle
    public double calculateArea() {
        return length * width;
    }

    // Method to calculate the perimeter of the rectangle
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}

public class pt7 {
    public static void main(String[] args) {
        // Creating a Rectangle object
        Rectangle1 rectangle = new Rectangle1(5.0, 3.0);

        // Accessing and modifying the length and width using getter and setter methods
        System.out.println("Initial Length: " + rectangle.getLength());
        System.out.println("Initial Width: " + rectangle.getWidth());

        // Modifying length and width
        rectangle.setLength(7.0);
        rectangle.setWidth(4.0);

        // Displaying modified values
        System.out.println("Modified Length: " + rectangle.getLength());
        System.out.println("Modified Width: " + rectangle.getWidth());

        // Calculating and displaying the area and perimeter
        System.out.println("Area: " + rectangle.calculateArea());
        System.out.println("Perimeter: " + rectangle.calculatePerimeter());
    }
}


