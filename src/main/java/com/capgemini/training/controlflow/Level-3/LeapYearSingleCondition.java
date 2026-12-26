import java.util.Scanner;

class LeapYearSingleCondition {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year from user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check Gregorian calendar year and leap year conditions
        if (year >= 1582 &&
            (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {

            // Display leap year result
            System.out.println(year + " is a Leap Year.");

        } else if (year >= 1582) {

            // Display non-leap year result
            System.out.println(year + " is not a Leap Year.");

        } else {

            // Display invalid year message
            System.out.println("Year must be 1582 or later.");
        }

        // Close Scanner
        input.close();
    }
}