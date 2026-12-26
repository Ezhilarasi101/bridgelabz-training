import java.time.LocalDate;

class DayOfWeek {
    public static void main(String[] args) {

        // Check whether three command-line arguments are provided
        if (args.length != 3) {
            System.out.println("Please provide month, day and year.");
            return;
        }

        // Get month, day and year from command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Validate the given date
        try {
            LocalDate date = LocalDate.of(year, month, day);

            // Initialize month and year for Zeller's formula
            int adjustedMonth = month;
            int adjustedYear = year;

            // Adjust January and February
            if (adjustedMonth == 1 || adjustedMonth == 2) {
                adjustedMonth = adjustedMonth + 12;
                adjustedYear--;
            }

            // Calculate year components
            int century = adjustedYear / 100;
            int yearOfCentury = adjustedYear % 100;

            // Calculate day of week using Zeller's Congruence
            int h = (day + (13 * (adjustedMonth + 1)) / 5
                     + yearOfCentury
                     + yearOfCentury / 4
                     + century / 4
                     + 5 * century) % 7;

            // Convert result to Sunday = 0 format
            int dayOfWeek = (h + 6) % 7;

            // Display the result
            System.out.println("Day of the Week: " + dayOfWeek);

        } catch (java.time.DateTimeException e) {

            // Display invalid date message
            System.out.println("Invalid date entered.");
        }

        // Command-line arguments do not require Scanner
    }
}