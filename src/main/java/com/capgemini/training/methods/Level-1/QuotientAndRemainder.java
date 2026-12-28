
import java.util.Scanner;

class QuotientAndRemainder {

    public static int[] findRemainderAndQuotient(int number, int divisor) {

        int quotient = number / divisor;
        int remainder = number % divisor;

        int[] result = {quotient, remainder};

        return result;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int divisor;

        System.out.print("Enter Number: ");
        number = input.nextInt();

        System.out.print("Enter Divisor: ");
        divisor = input.nextInt();

        if (divisor != 0) {

            int[] result = findRemainderAndQuotient(number, divisor);

            System.out.println("Quotient: " + result[0]);
            System.out.println("Remainder: " + result[1]);

        } else {
            System.out.println("Division by Zero is Not Allowed");
        }

        input.close();
    }
}
