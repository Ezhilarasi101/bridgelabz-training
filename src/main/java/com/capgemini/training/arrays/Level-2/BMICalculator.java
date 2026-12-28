
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number of persons
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        // Validate number of persons
        if (number <= 0) {
            System.out.println("Invalid number of persons.");
            input.close();
            return;
        }

        // Declare arrays
        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        // Get weight and height of persons
        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            // Get and validate weight
            System.out.print("Enter weight in kg: ");
            weight[i] = input.nextDouble();

            if (weight[i] <= 0) {
                System.out.println("Invalid weight. Enter again.");
                i--;
                continue;
            }

            // Get and validate height
            System.out.print("Enter height in meters: ");
            height[i] = input.nextDouble();

            if (height[i] <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
            }
        }

        // Calculate BMI and weight status
        for (int i = 0; i < number; i++) {

            // Calculate BMI
            bmi[i] = weight[i] / (height[i] * height[i]);

            // Determine weight status
            if (bmi[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] < 25) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display person details
        System.out.println("\nBMI REPORT");

        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + weight[i] + " kg");
            System.out.println("Height: " + height[i] + " m");
            System.out.printf("BMI: %.2f%n", bmi[i]);
            System.out.println("Status: " + weightStatus[i]);
        }

        // Close Scanner
        input.close();
    }
}
