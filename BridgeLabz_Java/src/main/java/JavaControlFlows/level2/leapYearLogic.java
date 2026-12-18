
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: leapYearLogic
 *
 * Explanation:
 * This program reads a year from the user and checks whether
 * it is a leap year using a single conditional expression.
 * A year is a leap year if it is divisible by 4 but not by 100,
 * or if it is divisible by 400.
 */

import java.util.Scanner;

public class leapYearLogic {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a year
        System.out.println("Enter the year: ");
        int y = sc.nextInt();

        // Check leap year conditions using logical AND and OR operators
        if (y>=1582 && ((y % 4 == 0 && y % 100 != 0) || y % 400 == 0)) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }
        // Close the Scanner stream
        sc.close();
    }
}
