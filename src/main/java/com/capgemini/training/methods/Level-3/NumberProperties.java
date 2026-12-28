import java.util.Scanner;

public class NumberProperties {

    static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= number / i; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean isNeon(int number) {
        int square = number * number;
        int sum = 0;

        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    static boolean isSpy(int number) {
        int sum = 0;
        int product = 1;

        do {
            int digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        } while (number > 0);

        return sum == product;
    }

    static boolean isAutomorphic(int number) {
        long square = (long) number * number;
        long divisor = 1;
        int temp = number;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        return square % divisor == number;
    }

    static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println("Prime number: " + isPrime(number));
        System.out.println("Neon number: " + isNeon(number));
        System.out.println("Spy number: " + isSpy(number));
        System.out.println("Automorphic number: " + isAutomorphic(number));
        System.out.println("Buzz number: " + isBuzz(number));

        input.close();
    }
}