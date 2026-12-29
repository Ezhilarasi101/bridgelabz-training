import java.util.Scanner;

public class NestedLoopFrequency {

    public static String[] findFrequency(String text) {

        char[] characters = text.toCharArray();

        int[] frequency = new int[characters.length];

        boolean[] counted = new boolean[characters.length];

        int uniqueCount = 0;

        for (int i = 0; i < characters.length; i++) {

            if (counted[i]) {
                continue;
            }

            frequency[i] = 1;

            for (int j = i + 1; j < characters.length; j++) {

                if (characters[i] == characters[j]) {

                    frequency[i]++;

                    counted[j] = true;
                }
            }

            uniqueCount++;
        }

        String[] result = new String[uniqueCount * 2];

        int index = 0;

        for (int i = 0; i < characters.length; i++) {

            if (!counted[i]) {

                result[index++] = String.valueOf(characters[i]);

                result[index++] = String.valueOf(frequency[i]);
            }
        }

        return result;
    }

    public static void displayFrequency(String[] result) {

        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i += 2) {

            System.out.println(result[i] + "\t\t"
                    + result[i + 1]);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String[] result = findFrequency(text);

        displayFrequency(result);

        scanner.close();
    }
}