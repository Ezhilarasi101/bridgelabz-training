
import java.util.Scanner;

public class FactorsArray {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate input
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Initialize maximum array capacity
        int maxFactor = 10;

        // Declare factors array
        int[] factors = new int[maxFactor];

        // Initialize index
        int index = 0;

        // Find factors of the number
        for (int i = 1; i <= number; i++) {

            // Check whether i is a factor
            if (number % i == 0) {

                // Increase array size if it is full
                if (index == factors.length) {

                    // Double the array capacity
                    maxFactor = maxFactor * 2;

                    // Create temporary array
                    int[] temp = new int[maxFactor];

                    // Copy existing factors
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    // Assign temporary array
                    factors = temp;
                }

                // Store factor in array
                factors[index] = i;

                // Increment index
                index++;
            }
        }

        // Display factors
        System.out.println("Factors of " + number + ":");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        // Close Scanner
        input.close();
    }
}
