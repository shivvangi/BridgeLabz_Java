
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: sumZeroNeg
 *
 * Explanation:
 * This program continuously accepts numbers from the user
 * and adds them to a running total. It stops accepting input
 * when the user enters zero or a negative number and displays
 * the final sum.
 */

import java.util.*;

public class sumZeroNeg {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Initialize total to store the sum of entered numbers
        double total = 0.0;

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        double n = sc.nextDouble();

        // Continue accepting numbers until a zero or negative number is entered
        while (true) {
            // Add the entered number to the running total
            total = total + n;
            // Ask the user to enter the next number
            System.out.println("Enter the number: ");
            n = sc.nextDouble();
            // Exit the loop if the entered number is zero or negative
            if (n <= 0) break;
        }
        // Display the final sum
        System.out.println("Total: " + total);
        // Close the Scanner stream
        sc.close();

    }
}
