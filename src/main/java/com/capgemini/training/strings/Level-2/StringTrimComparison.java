import java.util.Scanner;

public class StringTrimComparison {

    public static int[] findTrimIndexes(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start < text.length()
                && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end + 1};
    }

    public static String createSubstring(
            String text, int startIndex, int endIndex) {

        String result = "";

        for (int i = startIndex; i < endIndex; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(
            String firstString, String secondString) {

        if (firstString.length() != secondString.length()) {
            return false;
        }

        for (int i = 0; i < firstString.length(); i++) {

            if (firstString.charAt(i) != secondString.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string with spaces: ");
        String text = scanner.nextLine();

        int[] indexes = findTrimIndexes(text);

        String userDefinedResult = createSubstring(
                text, indexes[0], indexes[1]);

        String builtInResult = text.trim();

        System.out.println("User-defined trimmed string: "
                + userDefinedResult);

        System.out.println("Built-in trimmed string: "
                + builtInResult);

        System.out.println("Both results are same: "
                + compareStrings(userDefinedResult, builtInResult));

        scanner.close();
    }
}