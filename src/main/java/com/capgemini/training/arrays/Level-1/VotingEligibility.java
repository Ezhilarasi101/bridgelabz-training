
import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare an array to store ages of 10 students
        int[] ages = new int[10];

        // Get age inputs from the user
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check voting eligibility of each student
        for (int i = 0; i < ages.length; i++) {

            // Validate age
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            }

            // Check whether student can vote
            else if (ages[i] >= 18) {
                System.out.println("The student with age "
                        + ages[i] + " can vote.");
            }

            // Student is not eligible to vote
            else {
                System.out.println("The student with age "
                        + ages[i] + " cannot vote.");
            }
        }

        // Close Scanner
        input.close();
    }
}
