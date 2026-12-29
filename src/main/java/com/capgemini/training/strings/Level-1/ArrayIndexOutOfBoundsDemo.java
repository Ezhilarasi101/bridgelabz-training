import java.util.Scanner;

public class ArrayIndexOutOfBoundsDemo {

    // Method to generate exception
    public static void generateException(String[] names) {

        System.out.println(names[names.length]);
    }

    // Method to handle exception
    public static void handleException(String[] names) {

        try {
            System.out.println(names[names.length]);

        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("ArrayIndexOutOfBoundsException handled: "
                    + exception);

        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled: "
                    + exception);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] names = new String[3];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = scanner.next();
        }

        // Uncomment to generate exception
        // generateException(names);

        // Handle exception
        handleException(names);

        scanner.close();
    }
}