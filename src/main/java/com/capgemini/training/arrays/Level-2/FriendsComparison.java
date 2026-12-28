
import java.util.Scanner;

public class FriendsComparison {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare friends array
        String[] friends = {"Amar", "Akbar", "Anthony"};

        // Declare arrays for age and height
        int[] age = new int[friends.length];
        double[] height = new double[friends.length];

        // Get age and height of friends
        for (int i = 0; i < friends.length; i++) {

            System.out.println("\nEnter details of " + friends[i]);

            // Get and validate age
            System.out.print("Enter age: ");
            age[i] = input.nextInt();

            if (age[i] <= 0) {
                System.out.println("Invalid age. Enter again.");
                i--;
                continue;
            }

            // Get and validate height
            System.out.print("Enter height in cm: ");
            height[i] = input.nextDouble();

            if (height[i] <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
            }
        }

        // Initialize youngest and tallest indexes
        int youngestIndex = 0;
        int tallestIndex = 0;

        // Find youngest and tallest friend
        for (int i = 1; i < friends.length; i++) {

            // Find youngest friend
            if (age[i] < age[youngestIndex]) {
                youngestIndex = i;
            }

            // Find tallest friend
            if (height[i] > height[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display youngest friend
        System.out.println("\nYoungest Friend: "
                + friends[youngestIndex]);
        System.out.println("Age: " + age[youngestIndex]);

        // Display tallest friend
        System.out.println("\nTallest Friend: "
                + friends[tallestIndex]);
        System.out.println("Height: " + height[tallestIndex] + " cm");

        // Close Scanner
        input.close();
    }
}
