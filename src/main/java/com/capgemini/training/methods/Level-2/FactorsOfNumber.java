
import java.util.Scanner;

class FactorsOfNumber {

    public static int[] findFactors(int number) {

        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    public static int findSum(int[] factors) {

        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum = sum + factors[i];
        }

        return sum;
    }

    public static long findProduct(int[] factors) {

        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product = product * factors[i];
        }

        return product;
    }

    public static double findSumOfSquares(int[] factors) {

        double sumOfSquares = 0;

        for (int i = 0; i < factors.length; i++) {
            sumOfSquares = sumOfSquares + Math.pow(factors[i], 2);
        }

        return sumOfSquares;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;

        System.out.print("Enter a Number: ");
        number = input.nextInt();

        if (number <= 0) {
            System.out.println("Enter a Positive Number");
        } else {

            int[] factors = findFactors(number);

            int sum = findSum(factors);
            long product = findProduct(factors);
            double sumOfSquares = findSumOfSquares(factors);

            System.out.print("Factors: ");

            for (int i = 0; i < factors.length; i++) {
                System.out.print(factors[i] + " ");
            }

            System.out.println("\nSum of Factors: " + sum);
            System.out.println("Product of Factors: " + product);
            System.out.println("Sum of Squares: " + sumOfSquares);
        }

        input.close();
    }
}
