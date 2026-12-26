import java.util.Scanner;

class HarshadNumberChecker {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Store original number
        int originalNumber = number;

        // Initialize sum
        int sum = 0;

        // Check whether number is positive
        if (number > 0) {

            // Access each digit using while loop
            while (number != 0) {

                // Extract last digit
                int digit = number % 10;

                // Add digit to sum
                sum = sum + digit;

                // Remove last digit
                number = number / 10;
            }

            // Check whether number is divisible by digit sum
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber +
                                   " is a Harshad Number.");
            } else {
                System.out.println(originalNumber +
                                   " is not a Harshad Number.");
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}