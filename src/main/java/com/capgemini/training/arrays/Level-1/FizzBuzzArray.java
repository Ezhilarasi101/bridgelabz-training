
import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate input
        if (number <= 0) {
            System.out.println("Invalid input. Enter a positive integer.");
            input.close();
            return;
        }

        // Declare String array to store FizzBuzz results
        String[] results = new String[number + 1];

        // Generate FizzBuzz results from 0 to number
        for (int i = 0; i < results.length; i++) {

            // Check multiples of both 3 and 5
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            }

            // Check multiples of 3
            else if (i % 3 == 0) {
                results[i] = "Fizz";
            }

            // Check multiples of 5
            else if (i % 5 == 0) {
                results[i] = "Buzz";
            }

            // Store the number as a String
            else {
                results[i] = String.valueOf(i);
            }
        }

        // Display FizzBuzz results
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1)
                    + " = " + results[i]);
        }

        // Close Scanner
        input.close();
    }
}
