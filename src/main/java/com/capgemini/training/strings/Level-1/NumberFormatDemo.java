import java.util.Scanner;

public class NumberFormatDemo {

    // Method to generate exception
    public static void generateException(String text) {

        int number = Integer.parseInt(text);

        System.out.println("Number: " + number);
    }

    // Method to handle exception
    public static void handleException(String text) {

        try {
            int number = Integer.parseInt(text);

            System.out.println("Converted number: " + number);

        } catch (NumberFormatException exception) {
            System.out.println("NumberFormatException handled: "
                    + exception);

        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled: "
                    + exception);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a value: ");
        String text = scanner.next();

        // Uncomment to generate exception
        // generateException(text);

        // Handle exception
        handleException(text);

        scanner.close();
    }
}