import java.util.Scanner;
import java.util.Arrays;

public class FactorNumberChecker {

    static int[] findFactors(int number) {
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
                factors[index++] = i;
            }
        }

        return factors;
    }

    static int findGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    static int findSum(int[] factors) {
        int sum = 0;
        for (int factor : factors) {
            sum += factor;
        }
        return sum;
    }

    static long findProduct(int[] factors) {
        long product = 1;
        for (int factor : factors) {
            product *= factor;
        }
        return product;
    }

    static double findProductOfCubes(int[] factors) {
        double product = 1;
        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }
        return product;
    }

    static int sumOfProperFactors(int[] factors) {
        int sum = 0;

        for (int factor : factors) {
            if (factor != factors[factors.length - 1]) {
                sum += factor;
            }
        }
        return sum;
    }

    static boolean isPerfect(int number, int[] factors) {
        return sumOfProperFactors(factors) == number;
    }

    static boolean isAbundant(int number, int[] factors) {
        return sumOfProperFactors(factors) > number;
    }

    static boolean isDeficient(int number, int[] factors) {
        return sumOfProperFactors(factors) < number;
    }

    static int factorial(int number) {
        int result = 1;
        for (int i = 1; i <= number; i++) {
            result *= i;
        }
        return result;
    }

    static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;

        do {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        } while (temp > 0);

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
            input.close();
            return;
        }

        int[] factors = findFactors(number);

        System.out.println("Factors: " + Arrays.toString(factors));
        System.out.println("Greatest factor: " + findGreatestFactor(factors));
        System.out.println("Sum of factors: " + findSum(factors));
        System.out.println("Product of factors: " + findProduct(factors));
        System.out.println("Product of cubes: " + findProductOfCubes(factors));
        System.out.println("Perfect number: " + isPerfect(number, factors));
        System.out.println("Abundant number: " + isAbundant(number, factors));
        System.out.println("Deficient number: " + isDeficient(number, factors));
        System.out.println("Strong number: " + isStrong(number));

        input.close();
    }
}