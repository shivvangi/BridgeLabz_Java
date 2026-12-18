
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: countNum
 *
 * Explanation:
 * This program reads a positive integer from the user and
 * uses a while loop to print numbers in descending order,
 * starting from the entered number and ending at 1.
 */

import java.util.Scanner;

public class countNum {
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Continue the loop while the number is greater than zero
        while (n > 0) {
            // Print the current number
            System.out.println(n);
            // Decrease the number by 1
            n--;
        }
        // Close the Scanner stream
        sc.close();
    }
}

