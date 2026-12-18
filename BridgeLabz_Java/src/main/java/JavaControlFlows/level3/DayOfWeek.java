
package JavaControlFlows.level3;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: DayOfWeek
 *
 * Explanation:
 * This program accepts a date (day, month, and year) from the user.
 * It uses a mathematical formula to calculate the day of the week
 * and displays the corresponding weekday using a switch statement.
 */

import java.util.Scanner;

public class DayOfWeek {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the day, month, and year
        System.out.println("Enter the Day: ");
        int d = sc.nextInt();
        System.out.println("Enter the Month: ");
        int m = sc.nextInt();
        System.out.println("Enter the Year: ");
        int y = sc.nextInt();

        // Adjust the year by considering January and February as part of the previous year
        int y0 = y - (14 - m) / 12;

        // Calculate the year-based value used in the weekday formula
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Adjust the month so that March becomes month 0
        int m0 = m + 12 * ((14 - m) / 12) - 2;

        // Calculate the day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Display the corresponding day using the calculated value
        switch (d0) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;
        }
        // Close the Scanner stream
        sc.close();
    }
}
