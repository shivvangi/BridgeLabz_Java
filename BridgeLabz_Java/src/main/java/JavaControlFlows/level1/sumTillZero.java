
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: sumTillZero
 *
 * Explanation:
 * This program continuously accepts numbers from the user
 * and adds them to a running total until the user enters 0.
 * It then displays the final sum.
 */

import java.util.Scanner;

public class sumTillZero {
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Initialize total to store the sum of entered numbers
        double total = 0.0;

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        double n = sc.nextDouble();

        // Continue accepting numbers until the user enters 0
        while (n != 0) {
            // Add the entered number to the running total
            total = total + n;
            // Ask the user to enter the next number
            System.out.println("Enter the number: ");
            n = sc.nextDouble();
        }
        // Display the final sum
        System.out.println("Total: " + total);
        // Close the Scanner stream
        sc.close();
    }
}
