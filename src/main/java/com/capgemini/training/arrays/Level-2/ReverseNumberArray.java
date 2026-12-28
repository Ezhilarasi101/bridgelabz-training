
import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Store absolute value for digit extraction
        long temp = Math.abs(number);

        // Count number of digits
        int count = 0;

        // Count digits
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
        temp = Math.abs(number);

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int)(temp % 10);
            temp = temp / 10;
        }

        // Declare array to store reversed digits
        int[] reverse = new int[count];

        // Copy digits into reverse array
        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }

        // Display original digits
        System.out.println("Digits in original order:");

        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i] + " ");
        }

        // Display reversed number
        System.out.println("\nReversed number:");

        if (number < 0) {
            System.out.print("-");
        }

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        // Close Scanner
        input.close();
    }
}
