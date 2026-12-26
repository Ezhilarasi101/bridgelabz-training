import java.util.Scanner;

class DigitCounter {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get integer input from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Convert number to positive long value for digit counting
        long originalNumber = number;
        long tempNumber = Math.abs(originalNumber);

        // Initialize digit count
        int count = 0;

        // Count digits using while loop
        while (tempNumber != 0) {

            // Remove the last digit
            tempNumber = tempNumber / 10;

            // Increment digit count
            count++;
        }

        // Handle zero as a single-digit number
        if (originalNumber == 0) {
            count = 1;
        }

        // Display number of digits
        System.out.println("Number of digits in " + originalNumber +
                           " = " + count);

        // Close Scanner
        input.close();
    }
}