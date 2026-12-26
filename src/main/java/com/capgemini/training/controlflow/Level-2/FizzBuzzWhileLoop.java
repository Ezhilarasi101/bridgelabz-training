import java.util.Scanner;

class FizzBuzzWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {

            // Initialize counter
            int counter = 1;

            // Iterate using while loop
            while (counter <= number) {

                // Check multiples of both 3 and 5
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");

                // Check multiples of 3
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");

                // Check multiples of 5
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");

                // Print the number
                } else {
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}