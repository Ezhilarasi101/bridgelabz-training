
import java.util.Scanner;

class SumUsingRecursion {

    public static int calculateSumUsingRecursion(int number) {

        if (number == 1) {
            return 1;
        }

        return number + calculateSumUsingRecursion(number - 1);
    }

    public static int calculateSumUsingFormula(int number) {

        int sum = number * (number + 1) / 2;

        return sum;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;

        System.out.print("Enter a Natural Number: ");
        number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid Input. Enter a Natural Number.");
        } else {

            int recursiveSum = calculateSumUsingRecursion(number);

            int formulaSum = calculateSumUsingFormula(number);

            System.out.println("Sum Using Recursion: " + recursiveSum);
            System.out.println("Sum Using Formula: " + formulaSum);

            if (recursiveSum == formulaSum) {
                System.out.println("Both Results are Correct");
            } else {
                System.out.println("Results are Different");
            }
        }

        input.close();
    }
}
