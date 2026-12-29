public class NullPointerDemo {

    // Method to generate NullPointerException
    public static void generateException() {

        String text = null;

        System.out.println(text.length());
    }

    // Method to handle NullPointerException
    public static void handleException() {

        String text = null;

        try {
            System.out.println(text.length());

        } catch (NullPointerException exception) {
            System.out.println("NullPointerException handled: "
                    + exception);
        }
    }

    public static void main(String[] args) {

        // Uncomment to generate exception
        // generateException();

        // Handle the exception
        handleException();
    }
}