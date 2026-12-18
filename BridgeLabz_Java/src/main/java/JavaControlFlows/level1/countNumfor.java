
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: countNumfor
 *
 * Explanation:
 * This program reads an integer from the user and uses a for
 * loop to print numbers in descending order, starting from
 * the entered number and ending at 1.
 */

import java.util.Scanner;

public class countNumfor {
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Iterate from n down to 1, decrementing i after each iteration
        for (int i = n; i > 0; i--) {
            // Print the current value of i
            System.out.println(i);
        }
        // Close the Scanner stream
        sc.close();
    }
}
