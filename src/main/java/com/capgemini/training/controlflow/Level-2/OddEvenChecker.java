  import java.util.Scanner;

class OddEvenChecker {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is a natural number
        if (number >= 1) {

            // Iterate from 1 to the given number
            for (int i = 1; i <= number; i++) {

                // Check whether the number is even or odd
                if (i % 2 == 0) {
                    System.out.println(i + " is Even");
                } else {
                    System.out.println(i + " is Odd");
                }
            }

        } else {
            System.out.println("Please enter a natural number.");
        }

        // Close Scanner
        input.close();
    }
}