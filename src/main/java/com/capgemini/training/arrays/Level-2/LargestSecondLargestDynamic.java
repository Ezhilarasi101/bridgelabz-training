
import java.util.Scanner;

public class LargestSecondLargestDynamic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        long number = Math.abs(sc.nextLong());

        // Create an array with initial capacity
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract digits and store them
        while (number > 0) {

            // Increase array capacity when full
            if (index == maxDigit) {
                maxDigit = maxDigit + 10;

                // Create temporary array
                int[] temp = new int[maxDigit];

                // Copy existing elements
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                // Assign temporary array
                digits = temp;
            }

            digits[index] = (int) (number % 10);
            number = number / 10;
            index++;
        }

        // Initialize largest and second largest
        int largest = 0;
        int secondLargest = 0;

        // Find largest and second largest digits
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest
                    && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // Display results
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);

        sc.close();
    }
}
