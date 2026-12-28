
import java.util.Scanner;

class LengthUnitConverter {

    public static double convertYardsToFeet(double yards) {

        double yardsToFeet = 3;
        double feet = yards * yardsToFeet;

        return feet;
    }

    public static double convertFeetToYards(double feet) {

        double feetToYards = 0.333333;
        double yards = feet * feetToYards;

        return yards;
    }

    public static double convertMetersToInches(double meters) {

        double metersToInches = 39.3701;
        double inches = meters * metersToInches;

        return inches;
    }

    public static double convertInchesToMeters(double inches) {

        double inchesToMeters = 0.0254;
        double meters = inches * inchesToMeters;

        return meters;
    }

    public static double convertInchesToCentimeters(double inches) {

        double inchesToCm = 2.54;
        double centimeters = inches * inchesToCm;

        return centimeters;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double value;

        System.out.print("Enter Yards: ");
        value = input.nextDouble();
        System.out.println("Feet: " + convertYardsToFeet(value));

        System.out.print("Enter Feet: ");
        value = input.nextDouble();
        System.out.println("Yards: " + convertFeetToYards(value));

        System.out.print("Enter Meters: ");
        value = input.nextDouble();
        System.out.println("Inches: " + convertMetersToInches(value));

        System.out.print("Enter Inches: ");
        value = input.nextDouble();
        System.out.println("Meters: " + convertInchesToMeters(value));

        System.out.print("Enter Inches: ");
        value = input.nextDouble();
        System.out.println("Centimeters: " + convertInchesToCentimeters(value));

        input.close();
    }
}
