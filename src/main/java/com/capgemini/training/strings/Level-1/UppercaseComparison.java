import java.util.Scanner;

public class UppercaseComparison {

    public static String convertToUppercase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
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

        String userDefinedResult = convertToUppercase(text);

        String builtInResult = text.toUpperCase();

        System.out.println("User-defined uppercase: " + userDefinedResult);

        System.out.println("Built-in uppercase: " + builtInResult);

        System.out.println("Both results are same: "
                + compareStrings(userDefinedResult, builtInResult));

        scanner.close();
    }
}