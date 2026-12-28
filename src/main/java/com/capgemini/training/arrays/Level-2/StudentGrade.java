
import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number of students
        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        // Validate number of students
        if (number <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }

        // Declare arrays for subject marks
        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];

        // Declare arrays for percentage and grade
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Get marks of all students
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            // Get Physics marks
            System.out.print("Enter Physics marks: ");
            physics[i] = input.nextDouble();

            if (physics[i] < 0 || physics[i] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
                continue;
            }

            // Get Chemistry marks
            System.out.print("Enter Chemistry marks: ");
            chemistry[i] = input.nextDouble();

            if (chemistry[i] < 0 || chemistry[i] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
                continue;
            }

            // Get Maths marks
            System.out.print("Enter Maths marks: ");
            maths[i] = input.nextDouble();

            if (maths[i] < 0 || maths[i] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {

            // Calculate percentage
            double total = physics[i] + chemistry[i] + maths[i];
            percentage[i] = total / 3.0;

            // Determine grade
            if (percentage[i] >= 90) {
                grade[i] = "A";
            } else if (percentage[i] >= 80) {
                grade[i] = "B";
            } else if (percentage[i] >= 70) {
                grade[i] = "C";
            } else if (percentage[i] >= 60) {
                grade[i] = "D";
            } else if (percentage[i] >= 50) {
                grade[i] = "E";
            } else {
                grade[i] = "F";
            }
        }

        // Display student results
        System.out.println("\nSTUDENT RESULT");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        // Close Scanner
        input.close();
    }
}
