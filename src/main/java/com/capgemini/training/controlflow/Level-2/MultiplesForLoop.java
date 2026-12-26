import java.util.Scanner;

class MultiplesForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer below 100: ");
        int number = input.nextInt();

        // Define the upper limit
        int limit = 100;

        // Check whether the number is valid
        if (number > 0 && number < limit) {

            // Iterate from the given number to below 100
            for (int i = number; i < limit; i++) {

                // Check whether i is a multiple of number
                if (i % number == 0) {

                    // Display the multiple
                    System.out.println(i);
                }
            }

        } else {
            System.out.println("Please enter a positive integer below 100.");
        }

        // Close Scanner
        input.close();
    }
}