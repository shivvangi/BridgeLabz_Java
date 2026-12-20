package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: MatrixOperations
 *
 * Explanation:
 * This program creates random matrices and performs the matrix operations listed in the practice sheet.
 * Methods generate matrices, add and subtract matrices of compatible dimensions, multiply matrices when the column count of the first matches the row count of the second, and calculate transposes.
 * Separate methods calculate determinants for 2x2 and 3x3 matrices and find inverses when the determinant is non-zero.
 * A display method prints each matrix and operation result in a readable row-and-column format.
 * The main() method demonstrates the operations using the generated matrices.

 */

public class MatrixOperations {
    // Create a random matrix with values from 1 to 9
    public static double[][] createRandomMatrix(int rows, int columns) {
        double[][] matrix = new double[rows][columns];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < columns; j++)
                matrix[i][j] = (int) (Math.random() * 9) + 1;
        return matrix;
    }

    // Add two matrices of the same dimensions
    public static double[][] addMatrices(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                result[i][j] = a[i][j] + b[i][j];
        return result;
    }

    // Subtract the second matrix from the first
    public static double[][] subtractMatrices(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                result[i][j] = a[i][j] - b[i][j];
        return result;
    }

    // Multiply two compatible matrices
    public static double[][] multiplyMatrices(double[][] a, double[][] b) {
        double[][] result = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++)
                    result[i][j] += a[i][k] * b[k][j];
        return result;
    }

    // Find the transpose of a matrix
    public static double[][] transpose(double[][] matrix) {
        double[][] result = new double[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++)
                result[j][i] = matrix[i][j];
        return result;
    }

    // Find the determinant of a 2x2 matrix
    public static double determinant2x2(double[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    // Find the determinant of a 3x3 matrix
    public static double determinant3x3(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    // Find the inverse of a 2x2 matrix
    public static double[][] inverse2x2(double[][] m) {
        double det = determinant2x2(m);
        if (Math.abs(det) < 1.0E-9) return null;
        return new double[][]{
                {m[1][1] / det, -m[0][1] / det},
                {-m[1][0] / det, m[0][0] / det}
        };
    }

    // Find the inverse of a 3x3 matrix using cofactors and adjugate
    public static double[][] inverse3x3(double[][] m) {
        double det = determinant3x3(m);
        if (Math.abs(det) < 1.0E-9) return null;
        double[][] cof = new double[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                double[][] minor = new double[2][2];
                int r = 0;
                for (int x = 0; x < 3; x++) {
                    if (x == i) continue;
                    int c = 0;
                    for (int y = 0; y < 3; y++) {
                        if (y == j) continue;
                        minor[r][c++] = m[x][y];
                    }
                    r++;
                }
                cof[i][j] = Math.pow(-1, i + j) * determinant2x2(minor);
            }
        }
        double[][] adj = transpose(cof);
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                adj[i][j] /= det;
        return adj;
    }

    // Display a matrix
    public static void displayMatrix(double[][] matrix) {
        if (matrix == null) {
            System.out.println("Inverse does not exist because determinant is zero.");
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++)
                System.out.printf("%8.2f", matrix[i][j]);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Create random matrices for addition, subtraction, and multiplication
        double[][] a = createRandomMatrix(2, 2);
        double[][] b = createRandomMatrix(2, 2);
        System.out.println("Matrix A:");
        displayMatrix(a);
        System.out.println("Matrix B:");
        displayMatrix(b);

        // Display addition, subtraction, multiplication, and transpose
        System.out.println("A + B:");
        displayMatrix(addMatrices(a, b));
        System.out.println("A - B:");
        displayMatrix(subtractMatrices(a, b));
        System.out.println("A x B:");
        displayMatrix(multiplyMatrices(a, b));
        System.out.println("Transpose of A:");
        displayMatrix(transpose(a));

        // Display determinant and inverse for 2x2 matrix A
        System.out.println("Determinant of A: " + determinant2x2(a));
        System.out.println("Inverse of A:");
        displayMatrix(inverse2x2(a));

        // Create and process a random 3x3 matrix
        double[][] c = createRandomMatrix(3, 3);
        System.out.println("Matrix C:");
        displayMatrix(c);
        System.out.println("Determinant of C: " + determinant3x3(c));
        System.out.println("Inverse of C:");
        displayMatrix(inverse3x3(c));
    }
}
