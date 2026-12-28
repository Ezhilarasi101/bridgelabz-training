
import java.util.Scanner;

class MeasurementUnitConverter {

    public static double convertFahrenheitToCelsius(double fahrenheit) {

        double celsius = (fahrenheit - 32) * 5 / 9;

        return celsius;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {

        double fahrenheit = (celsius * 9 / 5) + 32;

        return fahrenheit;
    }

    public static double convertPoundsToKilograms(double pounds) {

        double poundsToKg = 0.453592;
        double kilograms = pounds * poundsToKg;

        return kilograms;
    }

    public static double convertKilogramsToPounds(double kilograms) {

        double kgToPounds = 2.20462;
        double pounds = kilograms * kgToPounds;

        return pounds;
    }

    public static double convertGallonsToLiters(double gallons) {

        double gallonsToLiters = 3.78541;
        double liters = gallons * gallonsToLiters;

        return liters;
    }

    public static double convertLitersToGallons(double liters) {

        double litersToGallons = 0.264172;
        double gallons = liters * litersToGallons;

        return gallons;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double value;

        System.out.print("Enter Fahrenheit: ");
        value = input.nextDouble();
        System.out.println("Celsius: " + convertFahrenheitToCelsius(value));

        System.out.print("Enter Celsius: ");
        value = input.nextDouble();
        System.out.println("Fahrenheit: " + convertCelsiusToFahrenheit(value));

        System.out.print("Enter Pounds: ");
        value = input.nextDouble();
        System.out.println("Kilograms: " + convertPoundsToKilograms(value));

        System.out.print("Enter Kilograms: ");
        value = input.nextDouble();
        System.out.println("Pounds: " + convertKilogramsToPounds(value));

        System.out.print("Enter Gallons: ");
        value = input.nextDouble();
        System.out.println("Liters: " + convertGallonsToLiters(value));

        System.out.print("Enter Liters: ");
        value = input.nextDouble();
        System.out.println("Gallons: " + convertLitersToGallons(value));

        input.close();
    }
}
