
import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Convert number to positive
        number = Math.abs(number);

        // Initialize temporary variable
        long temp = number;

        // Count number of digits
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp = temp / 10;
            }
        }

        // Declare array to store digits
        int[] digits = new int[count];

        // Extract digits and store in array
        temp = number;

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int)(temp % 10);
            temp = temp / 10;
        }

        // Declare frequency array for digits 0 to 9
        int[] frequency = new int[10];

        // Calculate frequency of each digit
        for (int i = 0; i < digits.length; i++) {

            // Increase frequency of the current digit
            frequency[digits[i]]++;
        }

        // Display frequency of each digit
        System.out.println("\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {

            // Display only digits that are present
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " = "
                        + frequency[i] + " time(s)");
            }
        }

        // Close Scanner
        input.close();
    }
}
