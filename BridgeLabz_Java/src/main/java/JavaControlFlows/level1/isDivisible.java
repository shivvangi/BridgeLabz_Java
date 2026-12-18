package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: IsDivisible
 *
 * Explanation:
 * This program reads an integer from the user using Scanner
 * and checks whether it is divisible by 5 using the modulus
 * operator. It displays the appropriate message based on
 * the result and closes the Scanner stream.
 */

import java.util.Scanner;

// Class to check whether a number is divisible by 5
public class isDivisible {

    // Main method: Entry point of the program
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number");

        // Read the entered integer
        int n = sc.nextInt();

        // Check whether the number is divisible by 5
        if (n % 5 == 0) {
            System.out.println(n + " is divisible by 5.");
        } else {
            System.out.println(n + " is not divisible by 5.");
        }

        // Close the Scanner stream
        sc.close();
    }
}
