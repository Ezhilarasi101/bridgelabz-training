
import java.util.Scanner;

class ChocolateDistribution {

    public static int[] findRemainderAndQuotient(int number, int divisor) {

        int quotient = number / divisor;
        int remainder = number % divisor;

        int[] result = {quotient, remainder};

        return result;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numberOfChocolates;
        int numberOfChildren;

        System.out.print("Enter Number of Chocolates: ");
        numberOfChocolates = input.nextInt();

        System.out.print("Enter Number of Children: ");
        numberOfChildren = input.nextInt();

        if (numberOfChildren > 0 && numberOfChocolates >= 0) {

            int[] result = findRemainderAndQuotient(
                    numberOfChocolates, numberOfChildren);

            System.out.println("Chocolates Each Child Gets: " + result[0]);

            System.out.println("Remaining Chocolates: " + result[1]);

        } else {
            System.out.println("Enter Valid Input");
        }

        input.close();
    }
}
