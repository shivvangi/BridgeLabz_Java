package JavaProgrammingElements.level1;
/*
3. Write a program to convert a fixed distance of 10.8 kilometers into miles using the conversion factor 1 km = 1.6 miles.


Hint =>
1. Store the distance in kilometers and the conversion factor.
2. Multiply the distance by the conversion factor to obtain miles.
3. Display the distance in kilometers and its equivalent in miles.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

// Class containing the solution for the documented practice problem.
public class KilometersToMile {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {

        // Store the distance in kilometers and conversion factor
        double kilometers = 10.8;
        double milesPerKilometer = 1.6;

        // Convert kilometers into miles
        double miles = kilometers * milesPerKilometer;

        // Display the converted distance
        System.out.println("The distance " + kilometers
                + " km in miles is " + miles);
    }
}