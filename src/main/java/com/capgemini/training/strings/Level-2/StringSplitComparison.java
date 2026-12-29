import java.util.Scanner;

public class StringSplitComparison {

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

        int[] startIndexes = new int[wordCount];
        int index = 0;
        insideWord = false;

        for (int i = 0; i < textLength; i++) {

            char ch = text.charAt(i);

            if (ch != ' ' && ch != '\t' && ch != '\n') {
                if (!insideWord) {
                    startIndexes[index++] = i;
                    insideWord = true;
                }
            } else {
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];

        for (int i = 0; i < wordCount; i++) {

            int start = startIndexes[i];
            int end = start;

            while (end < textLength) {
                char ch = text.charAt(end);

                if (ch == ' ' || ch == '\t' || ch == '\n') {
                    break;
                }

                end++;
            }

            String word = "";

            for (int j = start; j < end; j++) {
                word += text.charAt(j);
            }

            words[i] = word;
        }

        return words;
    }

    public static boolean compareArrays(String[] first, String[] second) {

        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = scanner.nextLine();

        String[] userDefinedWords = splitWords(text);

        // Handle empty input separately because split() returns
        // an array containing one empty string for an empty input.
        String[] builtInWords = text.trim().isEmpty()
                ? new String[0] : text.trim().split("\\s+");

        System.out.println("\nUser-defined words:");

        for (String word : userDefinedWords) {
            System.out.println(word);
        }

        System.out.println("\nBuilt-in words:");

        for (String word : builtInWords) {
            System.out.println(word);
        }

        System.out.println("\nBoth results are same: "
                + compareArrays(userDefinedWords, builtInWords));

        scanner.close();
    }
}