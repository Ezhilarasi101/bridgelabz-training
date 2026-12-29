import java.util.Scanner;

public class VotingEligibility {

    public static String[][] checkVotingEligibility(int[] ages) {

        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {

            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) {
                result[i][1] = "Invalid Age";
            } else if (ages[i] >= 18) {
                result[i][1] = "Can Vote";
            } else {
                result[i][1] = "Cannot Vote";
            }
        }

        return result;
    }

    public static void displayTable(String[][] result) {

        System.out.println("\nAge\t\tVoting Eligibility");
        System.out.println("--------------------------------");

        for (int i = 0; i < result.length; i++) {

            System.out.println(result[i][0] + "\t\t"
                    + result[i][1]);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int NUMBER_OF_STUDENTS = 10;

        int[] ages = new int[NUMBER_OF_STUDENTS];

        for (int i = 0; i < NUMBER_OF_STUDENTS; i++) {

            System.out.print("Enter age of student "
                    + (i + 1) + ": ");

            ages[i] = scanner.nextInt();
        }

        String[][] result = checkVotingEligibility(ages);

        displayTable(result);

        scanner.close();
    }
}