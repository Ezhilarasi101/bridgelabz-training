
import java.util.Scanner;

public class BMIUsing2DArray {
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

        // Declare 2D array for weight, height and BMI
        double[][] personData = new double[number][3];

        // Declare array for weight status
        String[] weightStatus = new String[number];

        // Get weight and height
        for (int i = 0; i < personData.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            // Get and validate weight
            System.out.print("Enter weight in kg: ");
            personData[i][0] = input.nextDouble();

            if (personData[i][0] <= 0) {
                System.out.println("Invalid weight. Enter again.");
                i--;
                continue;
            }

            // Get and validate height
            System.out.print("Enter height in meters: ");
            personData[i][1] = input.nextDouble();

            if (personData[i][1] <= 0) {
                System.out.println("Invalid height. Enter again.");
                i--;
            }
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personData.length; i++) {

            // Calculate BMI and store in third column
            personData[i][2] = personData[i][0]
                    / (personData[i][1] * personData[i][1]);

            // Determine weight status
            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display BMI report
        System.out.println("\nBMI REPORT");

        for (int i = 0; i < personData.length; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " m");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }

        // Close Scanner
        input.close();
    }
}
