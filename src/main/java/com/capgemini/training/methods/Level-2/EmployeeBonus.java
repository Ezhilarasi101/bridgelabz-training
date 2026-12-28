public class EmployeeBonus {

    static double[][] generateEmployeeDetails() {
        double[][] employees = new double[10][2];

        for (int i = 0; i < employees.length; i++) {
            employees[i][0] = (int) (Math.random() * 90000) + 10000;
            employees[i][1] = (int) (Math.random() * 11);
        }

        return employees;
    }

    static double[][] calculateBonus(double[][] employees) {
        double[][] updatedDetails = new double[10][2];

        for (int i = 0; i < employees.length; i++) {
            double salary = employees[i][0];
            double years = employees[i][1];

            double bonusRate = years > 5 ? 0.05 : 0.02;
            double bonus = salary * bonusRate;
            double newSalary = salary + bonus;

            updatedDetails[i][0] = newSalary;
            updatedDetails[i][1] = bonus;
        }

        return updatedDetails;
    }

    static void displaySalaryDetails(
            double[][] employees, double[][] updatedDetails) {

        double totalOldSalary = 0;
        double totalNewSalary = 0;
        double totalBonus = 0;

        System.out.println("\nEmployee Salary Details");
        System.out.println("Employee\tYears\tOld Salary\tNew Salary\tBonus");

        for (int i = 0; i < employees.length; i++) {
            double oldSalary = employees[i][0];
            double years = employees[i][1];
            double newSalary = updatedDetails[i][0];
            double bonus = updatedDetails[i][1];

            totalOldSalary += oldSalary;
            totalNewSalary += newSalary;
            totalBonus += bonus;

            System.out.printf(
                "%d\t\t%.0f\t%.2f\t\t%.2f\t\t%.2f%n",
                i + 1, years, oldSalary, newSalary, bonus
            );
        }

        System.out.println("\nTotal old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);
        System.out.println("Total bonus: " + totalBonus);
    }

    public static void main(String[] args) {
        double[][] employees = generateEmployeeDetails();
        double[][] updatedDetails = calculateBonus(employees);

        displaySalaryDetails(employees, updatedDetails);
    }
}