
import java.util.Scanner;

class SumOfNaturalNumbers {

    public int calculateSum(int number) {

        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum = sum + i;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int sum;

        SumOfNaturalNumbers calculator = new SumOfNaturalNumbers();

        System.out.print("Enter a Number: ");
        number = input.nextInt();

        sum = calculator.calculateSum(number);

        System.out.println("Sum of Natural Numbers: " + sum);

        input.close();
    }
}
