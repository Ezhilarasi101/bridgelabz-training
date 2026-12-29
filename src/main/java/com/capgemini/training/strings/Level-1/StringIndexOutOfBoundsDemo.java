import java.util.Scanner;

public class StringIndexOutOfBoundsDemo {

    // Method to generate exception
    public static void generateException(String text) {

        System.out.println(text.charAt(text.length()));
    }

    // Method to handle exception
    public static void handleException(String text) {

        try {
            System.out.println(text.charAt(text.length()));

        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("StringIndexOutOfBoundsException handled: "
                    + exception);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        // Uncomment to generate exception
        // generateException(text);

        // Handle exception
        handleException(text);

        scanner.close();
    }
}