
import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Declare arrays for employee salary and service years
        double[] salary = new double[10];
        double[] yearsOfService = new double[10];

        // Declare arrays for bonus and new salary
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        // Initialize total variables
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Get employee details
        for (int i = 0; i < salary.length; i++) {

            System.out.println("Employee " + (i + 1));

            // Get and validate salary
            System.out.print("Enter salary: ");
            salary[i] = input.nextDouble();

            if (salary[i] <= 0) {
                System.out.println("Invalid salary. Enter again.");
                i--;
                continue;
            }

            // Get and validate years of service
            System.out.print("Enter years of service: ");
            yearsOfService[i] = input.nextDouble();

            if (yearsOfService[i] < 0) {
                System.out.println("Invalid service years. Enter again.");
                i--;
            }
        }

        // Calculate bonus and new salary
        for (int i = 0; i < salary.length; i++) {

            // Calculate bonus based on service years
            if (yearsOfService[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }

            // Calculate new salary
            newSalary[i] = salary[i] + bonus[i];

            // Calculate totals
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];

            // Display employee details
            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + salary[i]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
        }

        // Display total company expenditure
        System.out.println("\nTotal Bonus: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        // Close Scanner
        input.close();
    }
}
