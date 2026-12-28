
import java.util.Scanner;

public class StudentGrade2D {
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

        // Declare 2D array for subject marks
        double[][] marks = new double[number][3];

        // Declare arrays for percentage and grade
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Get marks of students
        for (int i = 0; i < marks.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            // Get Physics marks
            System.out.print("Enter Physics marks: ");
            marks[i][0] = input.nextDouble();

            if (marks[i][0] < 0 || marks[i][0] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
                continue;
            }

            // Get Chemistry marks
            System.out.print("Enter Chemistry marks: ");
            marks[i][1] = input.nextDouble();

            if (marks[i][1] < 0 || marks[i][1] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
                continue;
            }

            // Get Maths marks
            System.out.print("Enter Maths marks: ");
            marks[i][2] = input.nextDouble();

            if (marks[i][2] < 0 || marks[i][2] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < marks.length; i++) {

            // Calculate total marks
            double total = 0;

            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }

            // Calculate percentage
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

        for (int i = 0; i < marks.length; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        // Close Scanner
        input.close();
    }
}
