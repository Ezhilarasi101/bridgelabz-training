import java.util.Scanner;

public class LowercaseComparison {

    public static String convertToLowercase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            result = result + ch;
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

        System.out.print("Enter complete text: ");
        String text = scanner.nextLine();

        String userDefinedResult = convertToLowercase(text);

        String builtInResult = text.toLowerCase();

        System.out.println("User-defined lowercase: " + userDefinedResult);

        System.out.println("Built-in lowercase: " + builtInResult);

        System.out.println("Both results are same: "
                + compareStrings(userDefinedResult, builtInResult));

        scanner.close();
    }
}