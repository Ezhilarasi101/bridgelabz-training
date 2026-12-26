import java.util.Scanner;

class MultiplicationTable {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define starting and ending values
        int startValue = 6;
        int endValue = 9;

        // Generate multiplication table from 6 to 9
        for (int i = startValue; i <= endValue; i++) {

            // Calculate multiplication result
            int result = number * i;

            // Display multiplication result
            System.out.println(number + " * " + i + " = " + result);
        }

        // Close Scanner
        input.close();
    }
}