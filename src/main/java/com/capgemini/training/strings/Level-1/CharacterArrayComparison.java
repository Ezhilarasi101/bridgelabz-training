import java.util.Scanner;

public class CharacterArrayComparison {

    public static char[] convertToCharArray(String text) {

        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        return characters;
    }

    public static boolean compareArrays(char[] firstArray, char[] secondArray) {

        if (firstArray.length != secondArray.length) {
            return false;
        }

        for (int i = 0; i < firstArray.length; i++) {
            if (firstArray[i] != secondArray[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        char[] userDefinedArray = convertToCharArray(text);

        char[] builtInArray = text.toCharArray();

        System.out.println("User-defined character array: "
                + new String(userDefinedArray));

        System.out.println("Built-in character array: "
                + new String(builtInArray));

        System.out.println("Both arrays are same: "
                + compareArrays(userDefinedArray, builtInArray));

        scanner.close();
    }
}