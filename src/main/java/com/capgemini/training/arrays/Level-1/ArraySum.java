
import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare array to store maximum 10 numbers
        double[] numbers = new double[10];

        // Initialize index
        int index = 0;

        // Get numbers until 0, negative number or maximum size
        while (true) {

            // Stop if array is full
            if (index == numbers.length) {
                System.out.println("Array is full.");
                break;
            }

            // Get number from user
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double number = input.nextDouble();

            // Stop if number is zero or negative
            if (number <= 0) {
                break;
            }

            // Store number in array
            numbers[index] = number;

            // Increment index
            index++;
        }

        // Initialize sum
        double sum = 0.0;

        // Display entered numbers and calculate sum
        System.out.println("Entered numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            sum += numbers[i];
        }

        // Display total
        System.out.println("Sum of numbers: " + sum);

        // Close Scanner
        input.close();
    }
}
