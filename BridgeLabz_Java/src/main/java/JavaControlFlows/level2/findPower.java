
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: findPower
 *
 * Explanation:
 * This program accepts a number and its power from the user.
 * It calculates the result by multiplying the number by itself
 * repeatedly for the specified number of times.
 */

import java.util.Scanner;

public class findPower {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the base number
        System.out.println("Enter the Number: ");
        int n = sc.nextInt();

        // Read the power (exponent)
        System.out.println("Enter the Power: ");
        int p = sc.nextInt();

        // Initialize result to 1
        int result = 1;

        // Multiply the number by itself p times
        for (int i = 1; i <= p; i++) {
            // Update result by multiplying it with the base number
            result *= n;
        }
        // Display the calculated power
        System.out.println("Result: " + result);
        // Close the Scanner stream
        sc.close();
    }
}
