import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter from city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from starting city to via city (miles): ");
        double fromToVia = input.nextDouble();

        System.out.print("Enter distance from via city to destination (miles): ");
        double viaToFinalCity = input.nextDouble();

        System.out.print("Enter time taken (hours): ");
        double timeTaken = input.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;

        System.out.println("Name: " + name);
        System.out.println("Travel route: " + fromCity + " to "
                + viaCity + " to " + toCity);
        System.out.println("Total distance: " + totalDistance + " miles");
        System.out.println("Total time taken: " + timeTaken + " hours");

        input.close();
    }
}