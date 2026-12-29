import java.util.Scanner;

public class PalindromeChecker {

    // Logic 1: Compare characters from both ends
    public static boolean checkPalindromeUsingLoop(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start < end) {

            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    // Logic 2: Recursive palindrome checking
    public static boolean checkPalindromeUsingRecursion(
            String text, int start, int end) {

        if (start >= end) {
            return true;
        }

        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        return checkPalindromeUsingRecursion(
                text, start + 1, end - 1);
    }

    // Reverse string using charAt()
    public static char[] reverseString(String text) {

        char[] reversed = new char[text.length()];

        int index = 0;

        for (int i = text.length() - 1; i >= 0; i--) {

            reversed[index] = text.charAt(i);

            index++;
        }

        return reversed;
    }

    // Logic 3: Compare original and reversed character arrays
    public static boolean checkPalindromeUsingArrays(String text) {

        char[] original = text.toCharArray();

        char[] reversed = reverseString(text);

        for (int i = 0; i < original.length; i++) {

            if (original[i] != reversed[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String text = scanner.nextLine();

        boolean result1 = checkPalindromeUsingLoop(text);

        boolean result2 = checkPalindromeUsingRecursion(
                text, 0, text.length() - 1);

        boolean result3 = checkPalindromeUsingArrays(text);

        System.out.println("\nPalindrome Results");

        System.out.println("Using loop: " + result1);

        System.out.println("Using recursion: " + result2);

        System.out.println("Using character arrays: " + result3);

        scanner.close();
    }
}