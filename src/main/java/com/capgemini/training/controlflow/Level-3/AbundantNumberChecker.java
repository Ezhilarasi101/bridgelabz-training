import java.util.Scanner;

class AbundantNumberChecker {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Initialize sum of divisors
        int sum = 0;

        // Check whether number is positive
        if (number > 0) {

            // Find all proper divisors
            for (int i = 1; i < number; i++) {

                // Check whether i perfectly divides number
                if (number % i == 0) {

                    // Add divisor to sum
                    sum = sum + i;
                }
            }

            // Compare sum of divisors with original number
            if (sum > number) {
                System.out.println(number + " is an Abundant Number.");
            } else {
                System.out.println(number + " is not an Abundant Number.");
            }

            // Display sum of proper divisors
            System.out.println("Sum of divisors: " + sum);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}