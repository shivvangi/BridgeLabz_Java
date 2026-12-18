
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: sumOfNatural
 *
 * Explanation:
 * This program reads a number from the user and checks whether
 * it is a non-negative integer. If valid, it calculates the sum
 * of natural numbers up to that number using the mathematical
 * formula and displays the result.
 */

import java.util.Scanner;

public class sumOfNatural {

    // Main method: Entry point of the program
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Check whether the entered number is non-negative
        if (n >= 0) {
            // Calculate the sum using the formula n * (n + 1) / 2
            int sum = (n * (n + 1)) / 2;
            // Display the calculated sum
            System.out.println("The sum of " + n + " natural numbers is: " + sum);

        } else {
            // Display a message if the number is negative
            System.out.println("The number " + n + " is not a natural number.");
        }
        // Close the Scanner stream
        sc.close();
    }
}
