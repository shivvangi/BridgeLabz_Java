
package JavaControlFlows.level2;

import jdk.jshell.SourceCodeAnalysis;

import java.util.Scanner;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: findMultiple
 *
 * Explanation:
 * This program accepts a number between 0 and 100.
 * It checks whether the number divides the values in the
 * specified range completely and prints the matching values.
 */

public class findMultiple {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read a number within the range of 0 to 100
        System.out.println("Enter the number below 100: ");
        int number = sc.nextInt();

        // Check whether the entered number is within the valid range
        if (number <= 100 && number >= 0) {
            // Iterate from 100 down to 1
            for (int i = 100; i <= 1; i--) {
                // Check whether the current value is divisible by the input number
                if (number % i == 0) {
                    // Print the matching value
                    System.out.println(i);
                    // Continue with the next iteration
                    continue;
                }
            }
        } else {

            // Display an error message for an invalid number
            System.out.println("invalid");
        }
        // Close the Scanner stream
        sc.close();
    }
}
