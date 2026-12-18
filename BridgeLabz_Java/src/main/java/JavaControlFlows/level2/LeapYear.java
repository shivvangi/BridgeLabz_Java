
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: LeapYear
 *
 * Explanation:
 * This program reads a year from the user and checks whether
 * it is a leap year based on the Gregorian calendar rules.
 * A year divisible by 400 is a leap year. A year divisible
 * by 4 is also a leap year if it is not divisible by 100.
 */

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a year
        System.out.println("Enter the year: ");
        int y = sc.nextInt();

        // Check whether the year value is greater than 1582
        if (y < 1582) {
            System.out.println("Not a Leap Year");
        }
        // Check whether the year is divisible by 400
        if (y % 400 == 0) {
            System.out.println("Leap Year");
            // Check whether the year is divisible by 4
        } else if (y % 4 == 0) {
            // Check whether the year is not divisible by 100
            if (y % 100 != 0) {
                System.out.println("Leap Year");
            } else {
                System.out.println("Not a Leap Year");
            }
        } else {
            // Display if the year does not satisfy leap year conditions
            System.out.println("Not a Leap Year");
        }
        // Close the Scanner stream
        sc.close();
    }
}
