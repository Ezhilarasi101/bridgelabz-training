import java.util.Scanner;

public class StudentScorecard {

    // Generate random two-digit marks
    public static int[][] generateMarks(int numberOfStudents) {

        int[][] marks = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {

            for (int j = 0; j < 3; j++) {

                marks[i][j] = 10 + (int) (Math.random() * 90);
            }
        }

        return marks;
    }

    // Calculate total, average and percentage
    public static double[][] calculateResults(int[][] marks) {

        double[][] results = new double[marks.length][3];

        for (int i = 0; i < marks.length; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = (double) total / 3;

            double percentage = (double) total / 300 * 100;

            results[i][0] = total;

            results[i][1] =
                    Math.round(average * 100.0) / 100.0;

            results[i][2] =
                    Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    // Calculate student grade
    public static String[][] calculateGrades(double[][] results) {

        String[][] grades = new String[results.length][1];

        for (int i = 0; i < results.length; i++) {

            double percentage = results[i][2];

            if (percentage >= 90) {
                grades[i][0] = "A";
            } else if (percentage >= 80) {
                grades[i][0] = "B";
            } else if (percentage >= 70) {
                grades[i][0] = "C";
            } else if (percentage >= 60) {
                grades[i][0] = "D";
            } else {
                grades[i][0] = "F";
            }
        }

        return grades;
    }

    // Display complete scorecard
    public static void displayScorecard(
            int[][] marks, double[][] results, String[][] grades) {

        System.out.println("\nSTUDENT SCORECARD");

        System.out.println(
                "Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade");

        for (int i = 0; i < marks.length; i++) {

            System.out.println(
                    (i + 1) + "\t"
                    + marks[i][0] + "\t"
                    + marks[i][1] + "\t\t"
                    + marks[i][2] + "\t"
                    + (int) results[i][0] + "\t"
                    + results[i][1] + "\t"
                    + results[i][2] + "%\t\t"
                    + grades[i][0]);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Number of students must be positive.");
            scanner.close();
            return;
        }

        int[][] marks = generateMarks(numberOfStudents);

        double[][] results = calculateResults(marks);

        String[][] grades = calculateGrades(results);

        displayScorecard(marks, results, grades);

        scanner.close();
    }
}