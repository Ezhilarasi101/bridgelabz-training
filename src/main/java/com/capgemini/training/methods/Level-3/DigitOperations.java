import java.util.Scanner;

public class DigitOperations {

    static int[] getDigits(int number) {
        String value = String.valueOf(number);
        int[] digits = new int[value.length()];

        for (int i = 0; i < value.length(); i++) {
            digits[i] = value.charAt(i) - '0';
        }
        return digits;
    }

    static int findSum(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }

    static int findSumOfSquares(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += (int) Math.pow(digit, 2);
        }
        return sum;
    }

    static boolean isHarshadNumber(int number, int[] digits) {
        int sum = findSum(digits);
        return sum != 0 && number % sum == 0;
    }

    static int[][] findFrequency(int[] digits) {
        int[][] frequency = new int[10][2];

        for (int i = 0; i < 10; i++) {
            frequency[i][0] = i;
        }

        for (int digit : digits) {
            frequency[digit][1]++;
        }

        return frequency;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] digits = getDigits(number);

        System.out.println("Sum of digits: " + findSum(digits));
        System.out.println("Sum of squares: " + findSumOfSquares(digits));
        System.out.println("Harshad number: " +
                isHarshadNumber(number, digits));

        int[][] frequency = findFrequency(digits);

        System.out.println("\nDigit\tFrequency");
        for (int i = 0; i < 10; i++) {
            if (frequency[i][1] > 0) {
                System.out.println(frequency[i][0] + "\t" +
                        frequency[i][1]);
            }
        }

        input.close();
    }
}