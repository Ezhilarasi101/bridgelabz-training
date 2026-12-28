import java.util.Arrays;
import java.util.Scanner;

public class PalindromeChecker {

    static int[] getDigits(int number) {
        String value = String.valueOf(number);
        int[] digits = new int[value.length()];

        for (int i = 0; i < value.length(); i++) {
            digits[i] = value.charAt(i) - '0';
        }
        return digits;
    }

    static int[] reverseArray(int[] digits) {
        int[] reversed = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    static boolean compareArrays(int[] first, int[] second) {
        return Arrays.equals(first, second);
    }

    static boolean isPalindrome(int[] digits) {
        return compareArrays(digits, reverseArray(digits));
    }

    static boolean isDuckNumber(int[] digits) {
        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int[] digits = getDigits(number);
        int[] reversed = reverseArray(digits);

        System.out.println("Digits: " + Arrays.toString(digits));
        System.out.println("Reversed digits: " + Arrays.toString(reversed));
        System.out.println("Arrays are equal: " +
                compareArrays(digits, reversed));
        System.out.println("Palindrome: " + isPalindrome(digits));
        System.out.println("Duck number: " + isDuckNumber(digits));

        input.close();
    }
}