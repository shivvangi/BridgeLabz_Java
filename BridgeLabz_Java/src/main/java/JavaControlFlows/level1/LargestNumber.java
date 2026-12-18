
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: LargestNumber
 *
 * Explanation:
 * This program reads three integers from the user and compares
 * them to identify the largest number. It displays the largest
 * number and closes the Scanner stream.
 */

import java.util.Scanner;

public class LargestNumber {
    // Main method: Entry point of the program
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);
        // Read the first number
        System.out.println("Enter the First number: ");
        int n1 = sc.nextInt();
        // Read the second number
        System.out.println("Enter the Second number: ");
        int n2 = sc.nextInt();
        // Read the third number
        System.out.println("Enter the Third number: ");
        int n3 = sc.nextInt();
        // Check whether the first number is greater than both other numbers
        if (n1 > n2 && n1 > n3) {
            System.out.println("First number is the largest");
            // Check whether the second number is greater than both other numbers
        } else if (n2 > n1 && n2 > n3) {
            System.out.println("Second number is the largest");
            // If neither first nor second is the largest, consider the third
        } else {
            System.out.println("Third number is the largest");
        }
        // Close the Scanner stream
        sc.close();
    }
}
