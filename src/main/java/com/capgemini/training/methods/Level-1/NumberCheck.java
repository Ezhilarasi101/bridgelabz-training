
import java.util.Scanner;

class NumberCheck {

    public int checkNumber(int number) {

        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int result;

        NumberCheck checker = new NumberCheck();

        System.out.print("Enter a Number: ");
        number = input.nextInt();

        result = checker.checkNumber(number);

        if (result == 1) {
            System.out.println(number + " is a Positive Number");
        } else if (result == -1) {
            System.out.println(number + " is a Negative Number");
        } else {
            System.out.println("The Number is Zero");
        }

        input.close();
    }
}
