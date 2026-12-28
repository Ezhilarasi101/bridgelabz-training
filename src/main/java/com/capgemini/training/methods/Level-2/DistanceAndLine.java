import java.util.Scanner;

public class DistanceAndLine {

    static double findDistance(double x1, double y1,
                               double x2, double y2) {
        double differenceX = x2 - x1;
        double differenceY = y2 - y1;

        return Math.sqrt(
            Math.pow(differenceX, 2) +
            Math.pow(differenceY, 2)
        );
    }

    static double[] findLineEquation(double x1, double y1,
                                     double x2, double y2) {
        if (x1 == x2) {
            return null; // Vertical line: x = constant
        }

        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter x1 and y1: ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();

        System.out.print("Enter x2 and y2: ");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();

        System.out.println("Euclidean distance: " +
                findDistance(x1, y1, x2, y2));

        double[] equation = findLineEquation(x1, y1, x2, y2);

        if (equation == null) {
            System.out.println("Line equation: x = " + x1);
        } else {
            System.out.println("Slope: " + equation[0]);
            System.out.println("Y-intercept: " + equation[1]);
            System.out.println("Line equation: y = " +
                    equation[0] + "x + " + equation[1]);
        }

        input.close();
    }
}