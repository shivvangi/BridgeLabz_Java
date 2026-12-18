package JavaProgrammingElements.level2;
/*
9. Write a program to accept the three side lengths of a triangular park and calculate how many rounds an athlete must complete to run 5 km.


Hint =>
1. Read the three side lengths of the triangular park in meters.
2. Add the three sides to calculate the park's perimeter.
3. Convert 5 kilometers into meters and divide the target distance by the perimeter to calculate the required rounds.
4. Display the total number of rounds and close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class AthleteRounds {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take the three sides of the triangular park
        System.out.print("Enter first side in meters: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = sc.nextDouble();

        // Calculate the perimeter of the triangular park
        double perimeter = side1 + side2 + side3;

        // Convert 5 kilometres into metres
        double distance = 5000;

        // Calculate the number of rounds required
        double rounds = distance / perimeter;

        // Display the result
        System.out.println("The total number of rounds the athlete " +
                "will run is " + rounds + " to complete 5 km");

        // Release the input resource after all values have been processed.
        sc.close();
    }
}