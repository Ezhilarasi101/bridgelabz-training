import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double total = 0.0;

        System.out.print("Enter a number: ");
        double number = sc.nextDouble();

        while (number != 0) {
            total = total + number;

            System.out.print("Enter another number: ");
            number = sc.nextDouble();
        }

        System.out.println("Total sum is: " + total);
    }
}