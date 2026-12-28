
import java.util.Scanner;

class UnitConverter {

    public static double convertKmToMiles(double kilometers) {

        double kmToMiles = 0.621371;
        double miles = kilometers * kmToMiles;

        return miles;
    }

    public static double convertMilesToKm(double miles) {

        double milesToKm = 1.60934;
        double kilometers = miles * milesToKm;

        return kilometers;
    }

    public static double convertMetersToFeet(double meters) {

        double metersToFeet = 3.28084;
        double feet = meters * metersToFeet;

        return feet;
    }

    public static double convertFeetToMeters(double feet) {

        double feetToMeters = 0.3048;
        double meters = feet * feetToMeters;

        return meters;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double value;

        System.out.print("Enter Kilometers: ");
        value = input.nextDouble();
        System.out.println("Miles: " + convertKmToMiles(value));

        System.out.print("Enter Miles: ");
        value = input.nextDouble();
        System.out.println("Kilometers: " + convertMilesToKm(value));

        System.out.print("Enter Meters: ");
        value = input.nextDouble();
        System.out.println("Feet: " + convertMetersToFeet(value));

        System.out.print("Enter Feet: ");
        value = input.nextDouble();
        System.out.println("Meters: " + convertFeetToMeters(value));

        input.close();
    }
}
