
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: SpringSeason
 *
 * Explanation:
 * This program reads the month and day from the user and checks
 * whether the given date falls within the spring season.
 * Spring season is considered from March 20 to June 20.
 */

import java.util.Scanner;

public class SpringSeason {
    // Main method: Entry point of the program
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);
        // Read the month
        System.out.println("Enter the month: ");
        int m = sc.nextInt();
        // Read the day
        System.out.println("Enter the day: ");
        int d = sc.nextInt();
        // Check whether the month is April or May
        if (m == 4 || m == 5) {
            System.out.println("It is a Spring Season");
            // Check whether the date is March 20 or later
        } else if (m == 3 && d >= 20) {
            System.out.println("It is a Spring Season");
            // Check whether the date is June 20 or earlier
        } else if (m == 6 && d <= 20) {
            System.out.println("It is a Spring Season");
            // Display if the date does not fall within spring
        } else {
            System.out.println("Not a Spring Season");
        }
        // Close the Scanner stream
        sc.close();
    }
}
