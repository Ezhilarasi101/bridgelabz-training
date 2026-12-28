
import java.util.Scanner;

class SmallestAndLargest {

    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {

        int smallest = number1;
        int largest = number1;

        if (number2 < smallest) {
            smallest = number2;
        }

        if (number3 < smallest) {
            smallest = number3;
        }

        if (number2 > largest) {
            largest = number2;
        }

        if (number3 > largest) {
            largest = number3;
        }

        int[] result = {smallest, largest};

        return result;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number1;
        int number2;
        int number3;

        System.out.print("Enter First Number: ");
        number1 = input.nextInt();

        System.out.print("Enter Second Number: ");
        number2 = input.nextInt();

        System.out.print("Enter Third Number: ");
        number3 = input.nextInt();

        int[] result = findSmallestAndLargest(number1, number2, number3);

        System.out.println("Smallest Number: " + result[0]);
        System.out.println("Largest Number: " + result[1]);

        input.close();
    }
}
