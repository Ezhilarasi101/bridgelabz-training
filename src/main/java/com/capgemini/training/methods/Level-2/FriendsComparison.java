
import java.util.Scanner;

class FriendsComparison {

    public static int findYoungestFriend(int[] ages) {

        int youngestIndex = 0;

        for (int i = 1; i < ages.length; i++) {

            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
        }

        return youngestIndex;
    }

    public static int findTallestFriend(double[] heights) {

        int tallestIndex = 0;

        for (int i = 1; i < heights.length; i++) {

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        return tallestIndex;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] friendNames = {"Amar", "Akbar", "Anthony"};

        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < friendNames.length; i++) {

            System.out.print("Enter Age of " + friendNames[i] + ": ");
            ages[i] = input.nextInt();

            System.out.print("Enter Height of " + friendNames[i] + " in cm: ");
            heights[i] = input.nextDouble();
        }

        int youngestIndex = findYoungestFriend(ages);

        int tallestIndex = findTallestFriend(heights);

        System.out.println("Youngest Friend: " + friendNames[youngestIndex]);

        System.out.println("Tallest Friend: " + friendNames[tallestIndex]);

        input.close();
    }
}
