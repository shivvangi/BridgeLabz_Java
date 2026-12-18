
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: getFactors
 *
 * Explanation:
 * This program accepts an integer from the user and finds
 * all its factors except the number itself by checking
 * which numbers divide it completely.
 */

import java.util.Scanner;

public class getFactors {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the number from the user
        System.out.println("Enter the number: ");
        int number = sc.nextInt();

        // Check all numbers from 1 to number - 1
        for (int i = 1; i < number; i++) {
            // Check whether the current number divides the input completely
            if (number % i == 0)
                System.out.println(i); // Print the factor
        }
        // Close the Scanner stream
        sc.close();
    }
}
