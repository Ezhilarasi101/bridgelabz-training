
import java.util.Scanner;

public class StudentVoteChecker {

    public boolean canStudentVote(int age) {

        if (age < 0) {
            return false;
        }

        if (age >= 18) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] studentAges = new int[10];

        StudentVoteChecker checker = new StudentVoteChecker();

        for (int i = 0; i < studentAges.length; i++) {

            System.out.print("Enter Age of Student " + (i + 1) + ": ");
            studentAges[i] = input.nextInt();

            boolean eligible = checker.canStudentVote(studentAges[i]);

            if (studentAges[i] < 0) {
                System.out.println("Invalid Age");
            } else if (eligible) {
                System.out.println("Student Can Vote");
            } else {
                System.out.println("Student Cannot Vote");
            }
        }

        input.close();
    }
}
