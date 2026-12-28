
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Declare array to store multiplication results
        int[] multiplicationResults = new int[10];

        // Calculate multiplication table
        for (int i = 0; i < multiplicationResults.length; i++) {
            multiplicationResults[i] = number * (i + 1);
        }

        // Display multiplication table
        for (int i = 0; i < multiplicationResults.length; i++) {
            System.out.println(number + " * " + (i + 1)
                    + " = " + multiplicationResults[i]);
        }

        // Close Scanner
        input.close();
    }
}
