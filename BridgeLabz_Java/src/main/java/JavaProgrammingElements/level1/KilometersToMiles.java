package JavaProgrammingElements.level1;
/*
8. Write a program to accept a distance in kilometers from the user and convert it into miles using 1 mile = 1.6 kilometers.


Hint =>
1. Create a Scanner object and read the distance in kilometers.
2. Divide the kilometer value by 1.6 to calculate the equivalent distance in miles.
3. Display the distance in kilometers and miles.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class KilometersToMiles {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read distance in kilometers from the user
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        // Convert kilometers into miles (1 mile = 1.6 km)
        double miles = km / 1.6;

        // Display the converted distance
        System.out.println("The total miles is " + miles
                + " mile for the given " + km + " km");

        // Release the input resource after all values have been processed.
        input.close();
    }
}