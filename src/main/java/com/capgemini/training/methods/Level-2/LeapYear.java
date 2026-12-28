
import java.util.Scanner;

class LeapYear {

    public static boolean checkLeapYear(int year) {

        boolean isLeapYear;

        if (year < 1582) {
            return false;
        }

        if ((year % 400 == 0) ||
            (year % 4 == 0 && year % 100 != 0)) {

            isLeapYear = true;

        } else {
            isLeapYear = false;
        }

        return isLeapYear;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int year;

        System.out.print("Enter a Year: ");
        year = input.nextInt();

        boolean result = checkLeapYear(year);

        if (year < 1582) {
            System.out.println("Enter a Year Greater Than or Equal to 1582");
        } else if (result) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is Not a Leap Year");
        }

        input.close();
    }
}
