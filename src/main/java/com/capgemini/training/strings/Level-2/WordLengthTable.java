import java.util.Scanner;

public class WordLengthTable {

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

    public static String[] splitWords(String text) {

        int textLength = findStringLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        for (int i = 0; i < textLength; i++) {

            char ch = text.charAt(i);

            if (ch != ' ' && ch != '\t' && ch != '\n') {
                if (!insideWord) {
                    wordCount++;
                    insideWord = true;
                }
            } else {
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        String currentWord = "";

        for (int i = 0; i < textLength; i++) {

            char ch = text.charAt(i);

            if (ch != ' ' && ch != '\t' && ch != '\n') {
                currentWord += ch;
            } else if (!currentWord.isEmpty()) {
                words[wordIndex++] = currentWord;
                currentWord = "";
            }
        }

        if (!currentWord.isEmpty()) {
            words[wordIndex] = currentWord;
        }

        return words;
    }

    public static String[][] createWordLengthArray(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {

            result[i][0] = words[i];

            int wordLength = findStringLength(words[i]);

            result[i][1] = String.valueOf(wordLength);
        }

        return result;
    }

    public static void displayTable(String[][] result) {

        System.out.println("\nWord\t\tLength");
        System.out.println("------------------------");

        for (int i = 0; i < result.length; i++) {

            System.out.println(result[i][0] + "\t\t"
                    + Integer.parseInt(result[i][1]));
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = scanner.nextLine();

        String[] words = splitWords(text);

        String[][] result = createWordLengthArray(words);

        displayTable(result);

        scanner.close();
    }
}