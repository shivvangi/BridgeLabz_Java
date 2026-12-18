
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: CheckFirstSmallest
 *
 * Explanation:
 * This program reads three integers from the user and checks
 * whether the first number is smaller than both the second
 * and third numbers. It displays the result and closes the
 * Scanner stream.
 */

import java.util.Scanner;

public class CheckFirstSmallest {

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

        // Check whether the first number is smaller than both other numbers
        if (n1 < n2 && n1 < n3) {
            System.out.println("The First number is the smallest");
        } else {
            System.out.println("The First number is not the smallest");
        }

        // Close the Scanner stream
        sc.close();
    }
}
