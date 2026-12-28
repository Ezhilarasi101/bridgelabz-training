
import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Declare array to store multiplication results
        int[] multiplicationResults = new int[4];

        // Calculate multiplication results from 6 to 9
        for (int i = 0; i < multiplicationResults.length; i++) {
            multiplicationResults[i] = number * (i + 6);
        }

        // Display multiplication table
        for (int i = 0; i < multiplicationResults.length; i++) {
            System.out.println(number + " * " + (i + 6)
                    + " = " + multiplicationResults[i]);
        }

        // Close Scanner
        input.close();
    }
}
