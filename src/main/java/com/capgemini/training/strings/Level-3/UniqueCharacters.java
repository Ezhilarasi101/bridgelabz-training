import java.util.Scanner;

public class UniqueCharacters {

    public static int findStringLength(String text) {

        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException exception) {
            return count;
        }
    }

    public static char[] findUniqueCharacters(String text) {

        int length = findStringLength(text);

        char[] uniqueCharacters = new char[length];

        int uniqueCount = 0;

        for (int i = 0; i < length; i++) {

            char currentCharacter = text.charAt(i);

            boolean isUnique = true;

            for (int j = 0; j < i; j++) {

                if (text.charAt(j) == currentCharacter) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                uniqueCharacters[uniqueCount] = currentCharacter;
                uniqueCount++;
            }
        }

        char[] result = new char[uniqueCount];

        for (int i = 0; i < uniqueCount; i++) {
            result[i] = uniqueCharacters[i];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        char[] result = findUniqueCharacters(text);

        System.out.print("Unique characters: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

        scanner.close();
    }
}