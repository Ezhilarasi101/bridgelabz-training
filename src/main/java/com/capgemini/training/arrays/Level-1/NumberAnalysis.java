
import java.util.Scanner;

public class NumberAnalysis {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare an array of 5 integers
        int[] numbers = new int[5];

        // Get 5 numbers from the user
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Check each number
        for (int i = 0; i < numbers.length; i++) {

            // Check positive number
            if (numbers[i] > 0) {
                System.out.println(numbers[i] + " is positive.");

                // Check even or odd
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is even.");
                } else {
                    System.out.println(numbers[i] + " is odd.");
                }
            }

            // Check negative number
            else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            }

            // Check zero
            else {
                System.out.println("The number is zero.");
            }
        }

        // Compare first and last elements
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First and last elements are equal.");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element is greater.");
        } else {
            System.out.println("Last element is greater.");
        }

        // Close Scanner
        input.close();
    }
}
