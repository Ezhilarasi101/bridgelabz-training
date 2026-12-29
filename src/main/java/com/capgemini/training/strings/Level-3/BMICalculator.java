import java.util.Scanner;

public class BMICalculator {

    public static String[][] calculateBMI(double[][] members) {

        String[][] result = new String[members.length][4];

        for (int i = 0; i < members.length; i++) {

            double weight = members[i][0];
            double height = members[i][1] / 100.0;

            double bmi = weight / (height * height);

            String status;

            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25) {
                status = "Normal";
            } else if (bmi < 30) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            result[i][0] = String.valueOf(members[i][1]);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.valueOf(
                    Math.round(bmi * 100.0) / 100.0);
            result[i][3] = status;
        }

        return result;
    }

    public static void displayResults(String[][] result) {

        System.out.println("\nPERSON BMI REPORT");
        System.out.println("Height\tWeight\tBMI\tStatus");

        for (int i = 0; i < result.length; i++) {

            System.out.println(result[i][0] + "\t"
                    + result[i][1] + "\t"
                    + result[i][2] + "\t"
                    + result[i][3]);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int NUMBER_OF_MEMBERS = 10;

        double[][] members = new double[NUMBER_OF_MEMBERS][2];

        for (int i = 0; i < NUMBER_OF_MEMBERS; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            members[i][0] = scanner.nextDouble();

            System.out.print("Enter height in cm: ");
            members[i][1] = scanner.nextDouble();

            if (members[i][0] <= 0 || members[i][1] <= 0) {
                System.out.println("Invalid weight or height.");
                i--;
            }
        }

        String[][] result = calculateBMI(members);

        displayResults(result);

        scanner.close();
    }
}