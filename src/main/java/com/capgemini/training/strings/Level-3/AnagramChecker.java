import java.util.Scanner;

public class AnagramChecker {

    public static boolean checkAnagrams(
            String firstText, String secondText) {

        if (firstText.length() != secondText.length()) {
            return false;
        }

        int[] firstFrequency = new int[256];

        int[] secondFrequency = new int[256];

        for (int i = 0; i < firstText.length(); i++) {

            char firstCharacter = firstText.charAt(i);

            char secondCharacter = secondText.charAt(i);

            firstFrequency[firstCharacter]++;

            secondFrequency[secondCharacter]++;
        }

        for (int i = 0; i < 256; i++) {

            if (firstFrequency[i] != secondFrequency[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String firstText = scanner.nextLine();

        System.out.print("Enter second string: ");
        String secondText = scanner.nextLine();

        boolean result = checkAnagrams(firstText, secondText);

        if (result) {
            System.out.println("Both strings are Anagrams.");
        } else {
            System.out.println("Both strings are not Anagrams.");
        }

        scanner.close();
    }
}