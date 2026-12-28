
import java.util.Scanner;

public class TwoDToOneDArray {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number of rows and columns
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate dimensions
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid array dimensions.");
            input.close();
            return;
        }

        // Declare 2D array
        int[][] matrix = new int[rows][columns];

        // Get elements of 2D array
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Declare 1D array
        int[] array = new int[rows * columns];

        // Initialize index
        int index = 0;

        // Copy 2D array elements into 1D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        // Display 2D array
        System.out.println("2D Array:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Display 1D array
        System.out.println("1D Array:");

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        // Close Scanner
        input.close();
    }
}
