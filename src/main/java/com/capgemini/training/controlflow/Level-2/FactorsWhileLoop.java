import java.util.Scanner;

class FactorsWhileLoop {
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

            // Find factors using while loop
            while (counter < number) {

                // Check whether counter perfectly divides number
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }

            // Print the number itself as a factor
            System.out.println(number);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner
        input.close();
    }
}