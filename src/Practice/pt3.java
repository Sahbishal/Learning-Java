package Practice;
class Calculator {

    // Method to add two integers
    public int calculate(int a, int b) {
        return a + b;
    }

    // Method to multiply two doubles
    public double calculate(double a, double b) {
        return a * b;
    }

    // Method to perform arithmetic operations based on the operator
    public int calculate(int a, int b, char operator) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b != 0) {
                    return a / b;
                } else {
                    System.out.println("Error: Division by zero.");
                    return 0;
                }
            default:
                System.out.println("Invalid operator.");
                return 0;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Testing calculate(int, int)
        System.out.println("Sum of 5 and 3: " + calc.calculate(5, 3));

        // Testing calculate(double, double)
        System.out.println("Product of 5.5 and 3.2: " + calc.calculate(5.5, 3.2));

        // Testing calculate(int, int, char)
        System.out.println("Difference of 10 and 4: " + calc.calculate(10, 4, '-'));
        System.out.println("Division of 20 and 4: " + calc.calculate(20, 4, '/'));
        System.out.println("Multiplication of 6 and 7: " + calc.calculate(6, 7, '*'));
        System.out.println("Invalid operation (5 % 2): " + calc.calculate(5, 2, '%'));
        System.out.println("Division by zero (5 / 0): " + calc.calculate(5, 0, '/'));
    }
}

