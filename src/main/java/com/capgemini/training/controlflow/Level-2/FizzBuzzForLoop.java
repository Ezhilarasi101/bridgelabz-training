import java.util.Scanner;

class FizzBuzzForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {

            // Iterate from 1 to the given number
            for (int i = 1; i <= number; i++) {

                // Check multiples of both 3 and 5 first
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");

                // Check multiples of 3
                } else if (i % 3 == 0) {
                    System.out.println("Fizz");

                // Check multiples of 5
                } else if (i % 5 == 0) {
                    System.out.println("Buzz");

                // Print the number if no condition matches
                } else {
                    System.out.println(i);
                }
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}