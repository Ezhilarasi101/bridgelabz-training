import java.util.Scanner;

public class UniqueCharacterFrequency {

    public static char[] findUniqueCharacters(String text) {

        char[] temporary = new char[text.length()];

        int count = 0;

        for (int i = 0; i < text.length(); i++) {

            char current = text.charAt(i);

            boolean found = false;

            for (int j = 0; j < count; j++) {

                if (temporary[j] == current) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temporary[count++] = current;
            }
        }

        char[] uniqueCharacters = new char[count];

        for (int i = 0; i < count; i++) {
            uniqueCharacters[i] = temporary[i];
        }

        return uniqueCharacters;
    }

    public static String[][] findCharacterFrequency(String text) {

        char[] uniqueCharacters = findUniqueCharacters(text);

        String[][] result =
                new String[uniqueCharacters.length][2];

        for (int i = 0; i < uniqueCharacters.length; i++) {

            int count = 0;

            for (int j = 0; j < text.length(); j++) {

                if (uniqueCharacters[i] == text.charAt(j)) {
                    count++;
                }
            }

            result[i][0] = String.valueOf(uniqueCharacters[i]);

            result[i][1] = String.valueOf(count);
        }

        return result;
    }

    public static void displayFrequency(String[][] result) {

        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i++) {

            System.out.println(result[i][0] + "\t\t"
                    + result[i][1]);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String[][] result = findCharacterFrequency(text);

        displayFrequency(result);

        scanner.close();
    }
}