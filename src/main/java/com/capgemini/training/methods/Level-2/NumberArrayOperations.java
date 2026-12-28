
import java.util.Scanner;

class NumberArrayOperations {

    public static boolean isPositive(int number) {

        return number > 0;
    }

    public static boolean isEven(int number) {

        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {

        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {

            System.out.print("Enter Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {

            if (isPositive(numbers[i])) {

                if (isEven(numbers[i])) {
                    System.out.println(numbers[i] + " is Positive and Even");
                } else {
                    System.out.println(numbers[i] + " is Positive and Odd");
                }

            } else if (numbers[i] < 0) {

                System.out.println(numbers[i] + " is Negative");

            } else {

                System.out.println("Number is Zero");
            }
        }

        int comparison = compare(numbers[0], numbers[numbers.length - 1]);

        if (comparison == 1) {
            System.out.println("First Element is Greater than Last Element");
        } else if (comparison == 0) {
            System.out.println("First and Last Elements are Equal");
        } else {
            System.out.println("First Element is Less than Last Element");
        }

        input.close();
    }
}
