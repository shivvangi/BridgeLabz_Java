
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: Factoral
 *
 * Explanation:
 * This program reads an integer from the user and calculates
 * its factorial using a while loop. It multiplies the numbers
 * from the entered number down to 1 and displays the result.
 */

import java.util.Scanner;

public class Factoral {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Initialize product to 1 for factorial calculation
        int prod = 1;

        // Continue multiplying while n is greater than 0
        while (n > 0) {
            // Multiply the current number with the product
            prod *= n;
            // Decrement n to calculate the factorial
            n--;
        }
        // Display the calculated factorial
        System.out.println("Factoral: " + prod);
        // Close the Scanner stream
        sc.close();
    }
}
