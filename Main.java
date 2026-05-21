
class Calculator {

    // Addition Methods
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    // Subtraction Methods
    int subtract(int a, int b) {
        return a - b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication Methods
    int multiply(int a, int b) {
        return a * b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    // Division Methods
    int divide(int a, int b) {

        try {
            return a / b;
        }

        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
            return 0;
        }
    }

    double divide(double a, double b) {

        if (b == 0) {
            System.out.println("Error: Cannot divide by zero");
            return 0;
        }

        return a / b;
    }

    // Scientific Functions
    double squareRoot(double number) {
        return Math.sqrt(number);
    }

    double power(double a, double b) {
        return Math.pow(a, b);
    }

    double sine(double angle) {
        return Math.sin(angle);
    }
}

public class ScientificCalculator {

    public static void main(String[] args) {

        // Creating object
        Calculator calc = new Calculator();

        // Addition
        System.out.println("Addition (int): " + calc.add(5, 10));
        System.out.println("Addition (double): " + calc.add(5.5, 2.3));

        // Subtraction
        System.out.println("Subtraction: " + calc.subtract(20, 5));

        // Multiplication
        System.out.println("Multiplication: " + calc.multiply(4, 5));

        // Division
        System.out.println("Division: " + calc.divide(20, 4));

        // Division by zero
        calc.divide(10, 0);

        // Scientific Operations
        System.out.println("Square Root: " + calc.squareRoot(25));

        System.out.println("Power: " + calc.power(2, 3));

        System.out.println("Sin Value: " + calc.sine(1.57));
    }
}