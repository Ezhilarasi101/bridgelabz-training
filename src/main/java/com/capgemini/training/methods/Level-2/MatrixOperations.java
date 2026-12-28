import java.util.Random;

public class MatrixOperations {

    static int[][] createMatrix(int rows, int columns) {
        int[][] matrix = new int[rows][columns];
        Random random = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = random.nextInt(9) + 1;
            }
        }

        return matrix;
    }

    static int[][] addMatrices(int[][] first, int[][] second) {
        int rows = first.length;
        int columns = first[0].length;
        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = first[i][j] + second[i][j];
            }
        }

        return result;
    }

    static int[][] subtractMatrices(int[][] first, int[][] second) {
        int rows = first.length;
        int columns = first[0].length;
        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = first[i][j] - second[i][j];
            }
        }

        return result;
    }

    static int[][] multiplyMatrices(int[][] first, int[][] second) {
        int rows = first.length;
        int columns = second[0].length;
        int common = first[0].length;

        if (common != second.length) {
            throw new IllegalArgumentException(
                "Matrix multiplication is not possible."
            );
        }

        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                for (int k = 0; k < common; k++) {
                    result[i][j] += first[i][k] * second[k][j];
                }
            }
        }

        return result;
    }

    static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;
        int[][] transpose = new int[columns][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        return transpose;
    }

    static int determinant2x2(int[][] matrix) {
        return matrix[0][0] * matrix[1][1]
             - matrix[0][1] * matrix[1][0];
    }

    static int determinant3x3(int[][] matrix) {
        return matrix[0][0] *
                    (matrix[1][1] * matrix[2][2]
                   - matrix[1][2] * matrix[2][1])
             - matrix[0][1] *
                    (matrix[1][0] * matrix[2][2]
                   - matrix[1][2] * matrix[2][0])
             + matrix[0][2] *
                    (matrix[1][0] * matrix[2][1]
                   - matrix[1][1] * matrix[2][0]);
    }

    static double[][] inverse2x2(int[][] matrix) {
        int determinant = determinant2x2(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[2][2];

        inverse[0][0] = (double) matrix[1][1] / determinant;
        inverse[0][1] = (double) -matrix[0][1] / determinant;
        inverse[1][0] = (double) -matrix[1][0] / determinant;
        inverse[1][1] = (double) matrix[0][0] / determinant;

        return inverse;
    }

    static double[][] inverse3x3(int[][] matrix) {
        int determinant = determinant3x3(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int[][] minor = new int[2][2];
                int rowIndex = 0;

                for (int r = 0; r < 3; r++) {
                    if (r == i) {
                        continue;
                    }

                    int columnIndex = 0;

                    for (int c = 0; c < 3; c++) {
                        if (c == j) {
                            continue;
                        }

                        minor[rowIndex][columnIndex] = matrix[r][c];
                        columnIndex++;
                    }

                    rowIndex++;
                }

                int cofactor = determinant2x2(minor);

                if ((i + j) % 2 != 0) {
                    cofactor = -cofactor;
                }

                // Transpose the cofactor matrix to get the adjugate.
                inverse[j][i] = (double) cofactor / determinant;
            }
        }

        return inverse;
    }

    static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%5d", value);
            }
            System.out.println();
        }
    }

    static void displayMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%10.3f", value);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] first = createMatrix(2, 2);
        int[][] second = createMatrix(2, 2);

        System.out.println("First matrix:");
        displayMatrix(first);

        System.out.println("\nSecond matrix:");
        displayMatrix(second);

        System.out.println("\nAddition:");
        displayMatrix(addMatrices(first, second));

        System.out.println("\nSubtraction:");
        displayMatrix(subtractMatrices(first, second));

        System.out.println("\nMultiplication:");
        displayMatrix(multiplyMatrices(first, second));

        System.out.println("\nTranspose of first matrix:");
        displayMatrix(transposeMatrix(first));

        System.out.println("\nDeterminant of first matrix:");
        System.out.println(determinant2x2(first));

        System.out.println("\nInverse of first matrix:");
        double[][] inverse = inverse2x2(first);

        if (inverse == null) {
            System.out.println("Inverse does not exist.");
        } else {
            displayMatrix(inverse);
        }

        // Demonstrate 3x3 determinant and inverse too.
        int[][] third = createMatrix(3, 3);

        System.out.println("\nThird matrix (3x3):");
        displayMatrix(third);

        System.out.println("\nDeterminant of 3x3 matrix:");
        System.out.println(determinant3x3(third));

        System.out.println("\nInverse of 3x3 matrix:");
        double[][] inverse3 = inverse3x3(third);

        if (inverse3 == null) {
            System.out.println("Inverse does not exist.");
        } else {
            displayMatrix(inverse3);
        }
    }
}