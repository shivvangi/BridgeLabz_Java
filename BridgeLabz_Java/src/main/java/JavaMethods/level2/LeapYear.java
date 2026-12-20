package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: LeapYearMethod
 *
 * Explanation:
 * This program takes a year as input from the user and passes it to the isLeapYear() method.
 * The method first checks that the year is within the Gregorian calendar range beginning at 1582.
 * It then applies the leap-year rules: a year must be divisible by 4 and not by 100, unless it is also divisible by 400.
 * The method returns true when the year is a leap year and false otherwise.
 * The main() method displays the result and closes the Scanner object.

 */

import java.util.Scanner;

public class LeapYearMethod {
    // Check whether a year is a leap year
    public static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year (1582 or later): ");
        int year = sc.nextInt();

        // Validate the year for the Gregorian calendar
        if (year < 1582) {
            System.err.println("Year must be 1582 or later.");
        } else if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
        sc.close();
    }
}
