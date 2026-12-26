import java.util.Scanner;

class PowerWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get base number from user
        System.out.print("Enter the number: ");
        int number = input.nextInt();

        // Get power from user
        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result
        int result = 1;

        // Check whether inputs are valid
        if (number > 0 && power >= 0) {

            // Initialize counter
            int counter = 0;

            // Calculate power using while loop
            while (counter < power) {

                // Multiply result by the number
                result = result * number;

                // Increment counter
                counter++;
            }

            // Display the result
            System.out.println(number + " raised to the power " +
                               power + " = " + result);

        } else {
            System.out.println("Please enter a positive number and a non-negative power.");
        }

        // Close Scanner
        input.close();
    }
}