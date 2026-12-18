
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: oddEven
 *
 * Explanation:
 * This program reads an integer from the user and uses a for
 * loop to iterate from 1 up to the entered number. It checks
 * whether each number is even or odd using the modulus operator
 * and displays the result.
 */

import java.util.Scanner;

public class oddEven {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Iterate through numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            // Check whether the current number is even
            if (i % 2 == 0) {
                System.out.println(i + " -> Even");
            } else {
                // Display odd if the number is not divisible by 2
                System.out.println(i + " -> Odd");
            }
        }
        // Close the Scanner stream
        sc.close();
    }
}
