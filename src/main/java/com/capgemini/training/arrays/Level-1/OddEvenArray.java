
import java.util.Scanner;

public class OddEvenArray {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate natural number
        if (number <= 0) {
            System.out.println("Invalid input. Enter a natural number.");
            input.close();
            return;
        }

        // Declare odd and even arrays
        int size = number / 2 + 1;
        int[] oddNumbers = new int[size];
        int[] evenNumbers = new int[size];

        // Initialize index variables
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers
        for (int i = 1; i <= number; i++) {

            // Store even numbers
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            }

            // Store odd numbers
            else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display odd numbers
        System.out.println("Odd numbers:");

        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display even numbers
        System.out.println("\nEven numbers:");

        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }

        // Close Scanner
        input.close();
    }
}
