
import java.util.Scanner;

class QuadraticEquation {

    public static double[] findRoots(double a, double b, double c) {

        double delta = Math.pow(b, 2) - (4 * a * c);

        double[] roots;

        if (a == 0) {

            System.out.println("Not a Quadratic Equation");
            return new double[0];

        } else if (delta > 0) {

            roots = new double[2];

            double squareRoot = Math.sqrt(delta);

            roots[0] = (-b + squareRoot) / (2 * a);
            roots[1] = (-b - squareRoot) / (2 * a);

        } else if (delta == 0) {

            roots = new double[1];

            roots[0] = -b / (2 * a);

        } else {

            roots = new double[0];
        }

        return roots;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter Value of a: ");
        a = input.nextDouble();

        System.out.print("Enter Value of b: ");
        b = input.nextDouble();

        System.out.print("Enter Value of c: ");
        c = input.nextDouble();

        double[] roots = findRoots(a, b, c);

        if (roots.length == 2) {

            System.out.println("Root 1: " + roots[0]);
            System.out.println("Root 2: " + roots[1]);

        } else if (roots.length == 1) {

            System.out.println("Root: " + roots[0]);

        } else if (a != 0) {

            System.out.println("No Real Roots");
        }

        input.close();
    }
}
