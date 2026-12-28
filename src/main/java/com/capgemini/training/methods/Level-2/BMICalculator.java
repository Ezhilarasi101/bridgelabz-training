
import java.util.Scanner;

class BMICalculator {

    public static void calculateBMI(double[][] persons) {

        for (int i = 0; i < persons.length; i++) {

            double weight = persons[i][0];
            double heightInCm = persons[i][1];

            double heightInMeters = heightInCm / 100;

            double bmi = weight / Math.pow(heightInMeters, 2);

            persons[i][2] = bmi;
        }
    }

    public static String[] findBMIStatus(double[][] persons) {

        String[] bmiStatus = new String[persons.length];

        for (int i = 0; i < persons.length; i++) {

            double bmi = persons[i][2];

            if (bmi < 18.5) {
                bmiStatus[i] = "Underweight";
            } else if (bmi < 25) {
                bmiStatus[i] = "Normal";
            } else if (bmi < 30) {
                bmiStatus[i] = "Overweight";
            } else {
                bmiStatus[i] = "Obese";
            }
        }

        return bmiStatus;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double[][] persons = new double[10][3];

        for (int i = 0; i < persons.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter Weight in Kg: ");
            persons[i][0] = input.nextDouble();

            System.out.print("Enter Height in Cm: ");
            persons[i][1] = input.nextDouble();

            if (persons[i][0] <= 0 || persons[i][1] <= 0) {
                System.out.println("Invalid Weight or Height");
                input.close();
                return;
            }
        }

        calculateBMI(persons);

        String[] status = findBMIStatus(persons);

        System.out.println("\nBMI REPORT");

        for (int i = 0; i < persons.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.println("Weight: " + persons[i][0] + " Kg");
            System.out.println("Height: " + persons[i][1] + " Cm");
            System.out.println("BMI: " + persons[i][2]);
            System.out.println("Status: " + status[i]);
        }

        input.close();
    }
}
