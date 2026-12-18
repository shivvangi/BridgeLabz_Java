package JavaProgrammingElements.level1;
/*
14. Write a program to accept a distance in feet and convert it into yards and miles using 3 feet = 1 yard and 1760 yards = 1 mile.


Hint =>
1. Read the distance in feet from the user.
2. Divide the distance in feet by 3 to convert it into yards.
3. Divide the yard value by 1760 to convert it into miles.
4. Display the distance in feet, yards, and miles, then close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class DistanceInFeetToYardAndMile {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the distance in feet
        System.out.print("Enter the distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Convert feet into yards (3 feet = 1 yard)
        double distanceInYards = distanceInFeet / 3;

        // Convert yards into miles (1760 yards = 1 mile)
        double distanceInMiles = distanceInYards / 1760;

        // Display the converted distances
        System.out.println("The distance in feet is " + distanceInFeet
                + ", in yards is " + distanceInYards
                + " and in miles is " + distanceInMiles);

        // Release the input resource after all values have been processed.
        input.close();
    }
}