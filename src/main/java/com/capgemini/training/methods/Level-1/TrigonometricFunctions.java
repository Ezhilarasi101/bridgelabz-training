
import java.util.Scanner;

class TrigonometricFunctions {

    public double[] calculateTrigonometricFunctions(double angle) {

        double radians = Math.toRadians(angle);

        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        double[] result = {sine, cosine, tangent};

        return result;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double angle;

        System.out.print("Enter Angle in Degrees: ");
        angle = input.nextDouble();

        TrigonometricFunctions calculator = new TrigonometricFunctions();

        double[] result = calculator.calculateTrigonometricFunctions(angle);

        System.out.println("Sine Value: " + result[0]);
        System.out.println("Cosine Value: " + result[1]);
        System.out.println("Tangent Value: " + result[2]);

        input.close();
    }
}
