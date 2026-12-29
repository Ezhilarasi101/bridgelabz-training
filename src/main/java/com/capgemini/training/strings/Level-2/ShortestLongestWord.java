import java.util.Scanner;

public class ShortestLongestWord {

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

            result[i][1] = String.valueOf(
                    findStringLength(words[i]));
        }

        return result;
    }

    public static int[] findShortestLongest(String[][] words) {

        int[] result = new int[2];

        if (words.length == 0) {
            return new int[]{-1, -1};
        }

        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < words.length; i++) {

            int currentLength = Integer.parseInt(words[i][1]);
            int shortestLength = Integer.parseInt(words[shortestIndex][1]);
            int longestLength = Integer.parseInt(words[longestIndex][1]);

            if (currentLength < shortestLength) {
                shortestIndex = i;
            }

            if (currentLength > longestLength) {
                longestIndex = i;
            }
        }

        result[0] = shortestIndex;
        result[1] = longestIndex;

        return result;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = scanner.nextLine();

        String[] words = splitWords(text);

        String[][] wordDetails = createWordLengthArray(words);

        int[] indexes = findShortestLongest(wordDetails);

        if (indexes[0] == -1) {
            System.out.println("No words found.");
        } else {
            System.out.println("Shortest word: "
                    + wordDetails[indexes[0]][0]);

            System.out.println("Shortest word length: "
                    + wordDetails[indexes[0]][1]);

            System.out.println("Longest word: "
                    + wordDetails[indexes[1]][0]);

            System.out.println("Longest word length: "
                    + wordDetails[indexes[1]][1]);
        }

        scanner.close();
    }
}