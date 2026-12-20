package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CalendarDisplay
 *
 * Explanation:
 * This program takes a month and year as input from the user and prepares the information needed to display that month's calendar.
 * A method returns the month name, another determines the number of days, and a leap-year method handles February correctly.
 * The program uses the Gregorian calendar algorithm from the practice sheet to calculate the weekday on which the first day of the month falls.
 * One loop prints the leading spaces before day 1, and a second loop prints all dates with aligned columns and starts a new line after Saturday.
 * Finally, the program closes the Scanner object.

 */

import java.util.Scanner;

public class CalendarDisplay {
    // Return the name of the month
    public static String getMonthName(int month) {
        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        return months[month - 1];
    }

    // Check whether a year is a leap year
    public static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    // Return the number of days in a month
    public static int getDaysInMonth(int month, int year) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month == 2 && isLeapYear(year)) return 29;
        return days[month - 1];
    }

    // Find the weekday of the first day using Gregorian calendar algorithm
    public static int getFirstDay(int month, int year) {
        int day = 1;
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        return (day + x + 31 * m0 / 12) % 7;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        // Validate the month and year
        if (month < 1 || month > 12 || year < 1) {
            System.err.println("Invalid month or year.");
            sc.close();
            return;
        }

        // Display the month calendar
        System.out.println("\n     " + getMonthName(month) + " " + year);
        System.out.println(" Sun Mon Tue Wed Thu Fri Sat");
        int firstDay = getFirstDay(month, year);
        for (int i = 0; i < firstDay; i++) System.out.print("    ");
        for (int day = 1; day <= getDaysInMonth(month, year); day++) {
            System.out.printf("%4d", day);
            if ((firstDay + day) % 7 == 0) System.out.println();
        }
        System.out.println();
        sc.close();
    }
}
