import java.util.Scanner;

class BMICalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get weight in kilograms
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();

        // Get height in centimeters
        System.out.print("Enter height in cm: ");
        double heightInCm = input.nextDouble();

        // Initialize BMI and weight status
        double bmi = 0.0;
        String weightStatus = "";

        // Validate weight and height
        if (weight > 0 && heightInCm > 0) {

            // Convert height from centimeters to meters
            double heightInMeters = heightInCm / 100.0;

            // Calculate BMI
            bmi = weight / (heightInMeters * heightInMeters);

            // Determine weight status
            if (bmi < 18.5) {
                weightStatus = "Underweight";

            } else if (bmi < 25) {
                weightStatus = "Normal Weight";

            } else if (bmi < 30) {
                weightStatus = "Overweight";

            } else {
                weightStatus = "Obese";
            }

            // Display BMI and weight status
            System.out.println("BMI: " + bmi);
            System.out.println("Weight Status: " + weightStatus);

        } else {
            System.out.println("Please enter valid positive values.");
        }

        // Close Scanner
        input.close();
    }
}