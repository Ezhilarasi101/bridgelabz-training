import java.util.Scanner;

class GradeCalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physicsMarks = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistryMarks = input.nextDouble();

        System.out.print("Enter Mathematics marks: ");
        double mathematicsMarks = input.nextDouble();

        // Define maximum marks for each subject
        double maximumMarks = 100.0;

        // Calculate total and average marks
        double totalMarks = physicsMarks + chemistryMarks + mathematicsMarks;
        double averageMarks = totalMarks / 3.0;

        // Initialize grade and remarks
        String grade = "";
        String remarks = "";

        // Validate subject marks
        if (physicsMarks >= 0 && physicsMarks <= maximumMarks &&
            chemistryMarks >= 0 && chemistryMarks <= maximumMarks &&
            mathematicsMarks >= 0 && mathematicsMarks <= maximumMarks) {

            // Determine grade based on average marks
            if (averageMarks >= 90) {
                grade = "A";
                remarks = "Excellent";

            } else if (averageMarks >= 80) {
                grade = "B";
                remarks = "Very Good";

            } else if (averageMarks >= 70) {
                grade = "C";
                remarks = "Good";

            } else if (averageMarks >= 60) {
                grade = "D";
                remarks = "Average";

            } else if (averageMarks >= 50) {
                grade = "E";
                remarks = "Pass";

            } else {
                grade = "F";
                remarks = "Fail";
            }

            // Display total, average, grade and remarks
            System.out.println("Total Marks: " + totalMarks);
            System.out.println("Average Marks: " + averageMarks);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);

        } else {
            System.out.println("Invalid marks. Enter marks between 0 and 100.");
        }

        // Close Scanner
        input.close();
    }
}