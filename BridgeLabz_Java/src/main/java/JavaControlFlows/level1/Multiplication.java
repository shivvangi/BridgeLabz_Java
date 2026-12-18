
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: Multiplication
 *
 * Explanation:
 * This program reads an integer from the user and uses a for
 * loop to print its multiplication table for numbers 6, 7, and 8.
 */

import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Iterate from 6 to 8 to generate the multiplication table
        for (int i = 6; i < 9; i++) {
            // Display the multiplication result
            System.out.println(n + " * " + i + " = " + n * i);
        }
        // Close the Scanner stream
        sc.close();
    }
}
