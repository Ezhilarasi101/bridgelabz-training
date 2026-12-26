import java.util.Scanner;

class GreatestFactorForLoop {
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

            // Iterate backwards from number - 1 to 1
            for (int i = number - 1; i >= 1; i--) {

                // Check whether i perfectly divides number
                if (number % i == 0) {

                    // Assign the greatest factor
                    greatestFactor = i;

                    // Exit loop after finding greatest factor
                    break;
                }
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