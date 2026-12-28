import java.util.Scanner;

public class StudentScorecard {

    static int[][] generateMarks(int numberOfStudents) {
        int[][] marks = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = (int) (Math.random() * 90) + 10;
            }
        }

        return marks;
    }

    static double[][] calculateResults(int[][] marks) {
        double[][] results = new double[marks.length][3];

        for (int i = 0; i < marks.length; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];

            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            results[i][0] = total;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    static void displayScorecard(int[][] marks, double[][] results) {
        System.out.println("\nStudent Scorecard");
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");

        for (int i = 0; i < marks.length; i++) {
            System.out.printf(
                "%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t%.2f%%%n",
                i + 1,
                marks[i][0],
                marks[i][1],
                marks[i][2],
                results[i][0],
                results[i][1],
                results[i][2]
            );
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Enter a valid number of students.");
            input.close();
            return;
        }

        int[][] marks = generateMarks(numberOfStudents);
        double[][] results = calculateResults(marks);

        displayScorecard(marks, results);

        input.close();
    }
}