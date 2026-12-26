import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get first number
        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        // Get second number
        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        // Get arithmetic operator
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Initialize result
        double result = 0.0;

        // Perform calculation using switch-case
        switch (op) {

            // Addition operation
            case "+":
                result = first + second;
                System.out.println("Addition: " + result);
                break;

            // Subtraction operation
            case "-":
                result = first - second;
                System.out.println("Subtraction: " + result);
                break;

            // Multiplication operation
            case "*":
                result = first * second;
                System.out.println("Multiplication: " + result);
                break;

            // Division operation
            case "/":

                // Check division by zero
                if (second != 0) {
                    result = first / second;
                    System.out.println("Division: " + result);
                } else {
                    System.out.println("Division by zero is not allowed.");
                }
                break;

            // Handle invalid operators
            default:
                System.out.println("Invalid Operator.");
        }

        // Close Scanner
        input.close();
    }
}