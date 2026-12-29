import java.util.Scanner;

public class StringComparison {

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

        System.out.print("Enter first string: ");
        String firstString = scanner.next();

        System.out.print("Enter second string: ");
        String secondString = scanner.next();

        boolean userDefinedResult =
                compareStrings(firstString, secondString);

        boolean builtInResult = firstString.equals(secondString);

        System.out.println("User-defined comparison: " + userDefinedResult);
        System.out.println("Built-in comparison: " + builtInResult);

        System.out.println("Both results are same: "
                + (userDefinedResult == builtInResult));

        scanner.close();
    }
}