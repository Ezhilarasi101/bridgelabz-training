import java.util.Scanner;

public class SubstringComparison {

    public static String createSubstring(String text, int startIndex, int endIndex) {

        String result = "";

        for (int i = startIndex; i < endIndex; i++) {
            result = result + text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String firstString, String secondString) {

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

        System.out.print("Enter a string: ");
        String text = scanner.next();

        System.out.print("Enter start index: ");
        int startIndex = scanner.nextInt();

        System.out.print("Enter end index: ");
        int endIndex = scanner.nextInt();

        try {
            if (startIndex < 0 || endIndex > text.length()
                    || startIndex > endIndex) {
                throw new IllegalArgumentException("Invalid substring indexes");
            }

            String userDefinedResult =
                    createSubstring(text, startIndex, endIndex);

            String builtInResult =
                    text.substring(startIndex, endIndex);

            System.out.println("User-defined substring: " + userDefinedResult);
            System.out.println("Built-in substring: " + builtInResult);

            System.out.println("Both results are same: "
                    + compareStrings(userDefinedResult, builtInResult));

        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }

        scanner.close();
    }
}