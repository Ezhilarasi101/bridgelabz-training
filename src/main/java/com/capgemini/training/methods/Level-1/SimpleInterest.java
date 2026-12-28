
import java.util.Scanner;

class SimpleInterest {

    public double calculateSimpleInterest(double principal, double rate, double time) {
        double simpleInterest = (principal * rate * time) / 100;
        return simpleInterest;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double principal;
        double rate;
        double time;
        double simpleInterest;

        SimpleInterest calculator = new SimpleInterest();

        System.out.print("Enter Principal Amount: ");
        principal = input.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rate = input.nextDouble();

        System.out.print("Enter Time in Years: ");
        time = input.nextDouble();

        simpleInterest = calculator.calculateSimpleInterest(principal, rate, time);

        System.out.println("The Simple Interest is " + simpleInterest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);

        input.close();
    }
}
