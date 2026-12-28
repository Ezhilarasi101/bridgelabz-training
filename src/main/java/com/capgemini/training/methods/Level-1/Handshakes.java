
import java.util.Scanner;

class Handshakes {

    public int calculateHandshakes(int numberOfStudents) {
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        return handshakes;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numberOfStudents;
        int totalHandshakes;

        Handshakes calculator = new Handshakes();

        System.out.print("Enter Number of Students: ");
        numberOfStudents = input.nextInt();

        totalHandshakes = calculator.calculateHandshakes(numberOfStudents);

        System.out.println("Maximum Number of Handshakes: " + totalHandshakes);

        input.close();
    }
}
