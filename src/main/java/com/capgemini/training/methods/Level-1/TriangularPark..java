
import java.util.Scanner;

class TriangularPark {

    public int calculateRounds(double side1, double side2, double side3) {

        double perimeter = side1 + side2 + side3;
        double totalDistance = 5000;

        int rounds = (int) Math.ceil(totalDistance / perimeter);

        return rounds;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double side1;
        double side2;
        double side3;
        int rounds;

        TriangularPark park = new TriangularPark();

        System.out.print("Enter First Side in Meters: ");
        side1 = input.nextDouble();

        System.out.print("Enter Second Side in Meters: ");
        side2 = input.nextDouble();

        System.out.print("Enter Third Side in Meters: ");
        side3 = input.nextDouble();

        rounds = park.calculateRounds(side1, side2, side3);

        System.out.println("Number of Rounds Required: " + rounds);

        input.close();
    }
}
