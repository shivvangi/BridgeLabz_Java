package JavaProgrammingElements.level1;
/*
1. Write a program to find Harry's age using his birth year 2000 and the assumed current year 2024.


Hint =>
1. Store Harry's birth year as 2000 and the current year as 2024.
2. Subtract the birth year from the current year to calculate his age.
3. Display Harry's age in 2024.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

// Class containing the solution for the documented practice problem.
public class FindAge {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {

        // Store Harry's birth year and the current year
        int birthYear = 2000;
        int currentYear = 2024;

        // Calculate Harry's age
        int age = currentYear - birthYear;

        // Display the calculated age
        System.out.println("Harry's age in " + currentYear + " is " + age);
    }
}
