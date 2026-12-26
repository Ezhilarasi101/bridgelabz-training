import java.util.Scanner;

class FactorsForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the number is positive
        if (number > 0) {

            // Find all factors of the number
            for (int i = 1; i < number; i++) {

                // Check whether i perfectly divides the number
                if (number % i == 0) {
                    System.out.println(i);
                }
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