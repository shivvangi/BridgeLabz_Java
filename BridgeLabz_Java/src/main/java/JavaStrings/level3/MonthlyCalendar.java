package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: MonthlyCalendar
 *
 * Explanation:
 * This program accepts a month and year from the user and displays the calendar for that month.
 * The getMonthName() method uses a String array to return the name of the selected month.
 * The isLeapYear() method applies the Gregorian leap-year rules, and getNumberOfDays() uses a days array to return the number of days in the month, adjusting February to 29 days in a leap year.
 * The getFirstDay() method applies the Gregorian calendar algorithm from the practice sheet to calculate the weekday index of the first day, where Sunday is zero.
 * The displayCalendar() method prints the month heading and weekday labels, uses a first for loop to print the leading spaces, and uses a second for loop to display every date with aligned spacing.
 * It starts a new line after Saturday so that each week appears on a separate row.
 * The main() method validates the month and year, calls the calendar display method, and closes the Scanner object.
 */

import java.util.Scanner;

public class MonthlyCalendar {

    // Store the names of all months
    public static String getMonthName(int month) {
        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        return months[month - 1];
    }

    // Check whether the given year is a leap year
    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // Find the number of days in the requested month
    public static int getNumberOfDays(int month, int year) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month == 2 && isLeapYear(year)) return 29;
        return days[month - 1];
    }

    // Calculate the weekday of the first day using the Gregorian calendar algorithm
    public static int getFirstDay(int month, int year) {
        int day = 1;
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        return (day + x + 31 * m0 / 12) % 7;
    }

    // Display the calendar for the selected month and year
    public static void displayCalendar(int month, int year) {
        int firstDay = getFirstDay(month, year);
        int numberOfDays = getNumberOfDays(month, year);

        // Display the month heading and weekday names
        System.out.println("\n      " + getMonthName(month) + " " + year);
        System.out.println(" Sun Mon Tue Wed Thu Fri Sat");

        // Print spaces before day 1 to align the first weekday
        for (int i = 0; i < firstDay; i++) System.out.print("    ");

        // Print all dates using a field width of three
        for (int day = 1; day <= numberOfDays; day++) {
            System.out.printf("%4d", day);

            // Move to a new line after Saturday
            if ((firstDay + day) % 7 == 0) System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept the month and year
        Scanner sc = new Scanner(System.in);

        // Take the month and year as input
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        // Validate the month and year
        if (month < 1 || month > 12 || year < 1) {
            System.out.println("Invalid month or year.");
        } else {
            // Display the calendar for the valid month and year
            displayCalendar(month, year);
        }

        // Close the Scanner object
        sc.close();
    }
}
