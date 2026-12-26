import java.util.Scanner;

class MultiplesWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Define upper limit
        int limit = 100;

        // Check whether the number is valid
        if (number > 0 && number < limit) {

            // Initialize counter
            int counter = number;

            // Find multiples using while loop
            while (counter < limit) {

                // Display the multiple
                System.out.println(counter);

                // Increment counter by the given number
                counter = counter + number;
            }

        } else {
            System.out.println("Please enter a positive integer below 100.");
        }

        // Close Scanner
        input.close();
    }
}