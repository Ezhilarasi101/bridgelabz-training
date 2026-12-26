import java.util.Scanner;

class PrimeNumberChecker {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize prime status
        boolean isPrime = true;

        // Check whether number is greater than 1
        if (number > 1) {

            // Check divisibility from 2 to number - 1
            for (int i = 2; i < number; i++) {

                // Check whether number is divisible by i
                if (number % i == 0) {

                    // Mark number as not prime
                    isPrime = false;

                    // Exit loop
                    break;
                }
            }

            // Display prime number result
            if (isPrime) {
                System.out.println(number + " is a Prime Number.");
            } else {
                System.out.println(number + " is not a Prime Number.");
            }

        } else {
            System.out.println("Prime numbers must be greater than 1.");
        }

        // Close Scanner
        input.close();
    }
}