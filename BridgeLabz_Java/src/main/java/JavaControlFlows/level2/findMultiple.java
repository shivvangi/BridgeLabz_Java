
package JavaControlFlows.level2;

import java.util.Scanner;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: findMultiple
 *
 * Explanation:
 * This program accepts a number below 100.
 * It finds and prints all multiples of that number
 * from 100 down to 1.
 */

public class findMultiple {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read user input
        System.out.println("Enter the number below 100: ");
        int number = sc.nextInt();

        // Check whether the entered number is valid
        if (number > 0 && number < 100) {
            // Iterate from 100 down to 1
            for (int i = 100; i >= 1; i--) {
                // Check whether i is a multiple of number
                if (i % number == 0) {

                    // Print the multiple
                    System.out.println(i);

                    // Move to the next iteration
                    continue;
                }
            }
        } else {

            // Display error message
            System.out.println("Invalid input");
        }
        // Close Scanner
        sc.close();
    }
}

