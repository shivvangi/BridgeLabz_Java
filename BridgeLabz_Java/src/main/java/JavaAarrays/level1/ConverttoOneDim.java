package JavaArrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: ConverttoOneDim
 *
 * Explanation:
 * This program takes the number of rows and columns as input from
 * the user and creates a two-dimensional integer array of the
 * specified size. It then uses nested for loops to accept and
 * store elements in the two-dimensional array. Another set of
 * nested for loops is used to traverse the 2D array and copy all
 * its elements into a one-dimensional array. A separate index
 * variable is used to keep track of the position in the 1D array.
 * Finally, the program displays all the elements of the
 * one-dimensional array and closes the Scanner object.
 */

import java.util.Scanner;

public class ConverttoOneDim {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the number of rows
        System.out.println("Enter the number of rows: ");
        int rows = sc.nextInt();

        // Ask the user to enter the number of columns
        System.out.println("Enter the number of columns: ");
        int columns = sc.nextInt();

        // Declare a 2D array to store elements in rows and columns
        int[][] arr = new int[rows][columns];

        // Declare a 1D array to store all elements of the 2D array
        int[] a = new int[rows * columns];

        // Use nested for loops to take input for the 2D array
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                // Ask the user to enter a number
                System.out.println("Enter the number: ");
                // Store the entered number at the current row and column
                arr[i][j] = sc.nextInt();
            }
        }

        // Initialize an index variable for the 1D array
        int k = 0;

        // Traverse the 2D array using nested for loops
        for(int i=0; i<rows; i++){
            for(int j=0; j<columns; j++){
                // Copy each 2D array element into the 1D array and increment k
                a[k++] = arr[i][j];
            }
        }
        // Display the heading for the elements of the 1D array
        System.out.println("Elements of 1D array:");
        // Traverse the 1D array and display all its elements
        for(int i=0; i<a.length; i++){
            System.out.print(a[i] + " ");
        }
        // Close the Scanner object
        sc.close();
    }
}