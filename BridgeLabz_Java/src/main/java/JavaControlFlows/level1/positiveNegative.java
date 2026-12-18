
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: positiveNegative
 *
 * Explanation:
 * This program reads an integer from the user and checks
 * whether the number is positive, negative, or zero using
 * if-else-if conditional statements.
 */

import java.util.Scanner;

public class positiveNegative {

    // Main method: Entry point of the program
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Check whether the number is positive
        if (n > 0) {
            System.out.println("positive");

            // Check whether the number is negative
        } else if (n < 0) {
            System.out.println("negative");

            // If neither condition is true, the number is zero
        } else {
            System.out.println("zero");
        }

        // Close the Scanner stream
        sc.close();
    }
}
