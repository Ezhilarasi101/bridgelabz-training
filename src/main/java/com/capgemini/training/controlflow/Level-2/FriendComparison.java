import java.util.Scanner;

class FriendComparison {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get ages of three friends
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Get heights of three friends
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Check whether the inputs are valid
        if (amarAge > 0 && akbarAge > 0 && anthonyAge > 0 &&
            amarHeight > 0 && akbarHeight > 0 && anthonyHeight > 0) {

            // Find the youngest friend
            if (amarAge <= akbarAge && amarAge <= anthonyAge) {
                System.out.println("Youngest friend: Amar");
            } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
                System.out.println("Youngest friend: Akbar");
            } else {
                System.out.println("Youngest friend: Anthony");
            }

            // Find the tallest friend
            if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
                System.out.println("Tallest friend: Amar");
            } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
                System.out.println("Tallest friend: Akbar");
            } else {
                System.out.println("Tallest friend: Anthony");
            }

        } else {
            System.out.println("Please enter valid positive values.");
        }

        // Close Scanner
        input.close();
    }
}