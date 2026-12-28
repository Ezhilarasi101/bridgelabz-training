
import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare array to store heights of 11 players
        double[] heights = new double[11];

        // Get heights from the user
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();

            // Validate height
            if (heights[i] <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
            }
        }

        // Initialize sum
        double sum = 0.0;

        // Calculate sum of all heights
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate mean height
        double mean = sum / heights.length;

        // Display mean height
        System.out.println("Mean height of football players: " + mean);

        // Close Scanner
        input.close();
    }
}
