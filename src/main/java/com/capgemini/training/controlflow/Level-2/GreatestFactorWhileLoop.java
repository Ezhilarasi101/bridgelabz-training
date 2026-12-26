import java.util.Scanner;

class GreatestFactorWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Initialize greatest factor
        int greatestFactor = 1;

        // Check whether the number is positive
        if (number > 0) {

            // Initialize counter from number - 1
            int counter = number - 1;

            // Iterate backwards using while loop
            while (counter >= 1) {

                // Check whether counter perfectly divides number
                if (number % counter == 0) {

                    // Assign the greatest factor
                    greatestFactor = counter;

                    // Exit loop
                    break;
                }

                // Decrement counter
                counter--;
            }

            // Display greatest factor
            System.out.println("Greatest factor beside itself: " +
                               greatestFactor);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}