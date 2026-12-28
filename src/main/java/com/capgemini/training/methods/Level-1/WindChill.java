
import java.util.Scanner;

class WindChill {

    public double calculateWindChill(double temperature, double windSpeed) {

        double windChill = 35.74
                + (0.6215 * temperature)
                + ((0.4275 * temperature - 35.75)
                * Math.pow(windSpeed, 0.16));

        return windChill;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double temperature;
        double windSpeed;
        double windChill;

        WindChill calculator = new WindChill();

        System.out.print("Enter Temperature in Fahrenheit: ");
        temperature = input.nextDouble();

        System.out.print("Enter Wind Speed in Miles per Hour: ");
        windSpeed = input.nextDouble();

        windChill = calculator.calculateWindChill(temperature, windSpeed);

        System.out.println("Wind Chill Temperature: " + windChill);

        input.close();
    }
}
