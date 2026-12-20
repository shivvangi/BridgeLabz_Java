package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: SpringSeason
 *
 * Explanation:
 * This program accepts the month and day as command-line arguments and converts them into integer values.
 * It passes both values to the isSpringSeason() method, which checks whether the date falls within the spring period.
 * The method considers spring to run from March 20 through June 20, including both boundary dates, and returns true or false.
 * The main() method displays the appropriate message based on the returned boolean value.

 */

public class SpringSeason {
    // Check whether the date falls in spring season
    public static boolean isSpringSeason(int month, int day) {
        if (month < 1 || month > 12 || day < 1 || day > 31) return false;
        if (month == 3) return day >= 20;
        if (month == 4 || month == 5) return true;
        if (month == 6) return day <= 20;
        return false;
    }
    public static void main(String[] args) {
        // Check command-line arguments
        if (args.length != 2) {
            System.out.println("Usage: java SpringSeason <month> <day>");
            return;
        }
        try {
            // Read month and day from command line
            int month = Integer.parseInt(args[0]);
            int day = Integer.parseInt(args[1]);
            // Display whether it is spring season
            System.out.println(isSpringSeason(month, day) ?
                    "Its a Spring Season" : "Not a Spring Season");
        } catch (NumberFormatException e) {
            System.err.println("Month and day must be integers.");
        }
    }
}