
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: greatestFactor
 *
 * Explanation:
 * This program accepts an integer from the user and finds
 * its greatest factor other than itself by checking numbers
 * in descending order until it finds a factor.
 */

import java.util.Scanner;

public class greatestFactor {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the number from the user
        System.out.println("Enter the number: ");
        int number = sc.nextInt();

        // Initialize the greatest factor to 1
        int greatestFactor = 1;

        // Check numbers from number - 1 down to 1
        for (int i = number - 1; i >= 1; i--) {
            // Check whether the current number is a factor
            if (number % i == 0) {
                // Store the first factor found
                greatestFactor = i;
                // Stop because factors are checked in descending order
                break;
            }
        }
        // Display the greatest factor
        System.out.println("The greatest factor is: " + greatestFactor);
        // Close the Scanner stream
        sc.close();
    }
}
