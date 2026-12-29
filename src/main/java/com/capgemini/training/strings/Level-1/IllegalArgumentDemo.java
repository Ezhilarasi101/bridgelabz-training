import java.util.Scanner;

public class IllegalArgumentDemo {

    // Method to generate exception
    public static void generateException(String text) {

        System.out.println(text.substring(4, 2));
    }

    // Method to handle exception
    public static void handleException(String text) {

        try {
            System.out.println(text.substring(4, 2));

        } catch (IllegalArgumentException exception) {
            System.out.println("IllegalArgumentException handled: "
                    + exception);

        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled: "
                    + exception);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string with at least 5 characters: ");
        String text = scanner.next();

        // Uncomment to generate exception
        // generateException(text);

        // Handle exception
        handleException(text);

        scanner.close();
    }
}