
package JavaControlFlows.level3;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: NoOfDigits
 *
 * Explanation:
 * This program accepts an integer from the user and counts
 * the number of digits by repeatedly dividing the number by 10
 * until it becomes zero.
 */

import java.util.Scanner;

public class NoOfDigits {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the integer from the user
        System.out.println("Enter the Integer: ");
        int number = sc.nextInt();

        // Initialize the digit counter
        int count = 0;

        // Continue until the number becomes zero
        while (number != 0) {
            // Remove the last digit from the number
            number = number / 10;
            // Increment the digit count
            count++;
        }
        // Display the total number of digits
        System.out.println("The number of digits are: " + count);
        // Close the Scanner stream
        sc.close();
    }
}
