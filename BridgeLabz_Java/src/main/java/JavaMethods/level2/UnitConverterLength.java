
/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: UnitConverterLength
 *
 * Explanation:
 * This program accepts length values from the user and uses static methods to perform the required unit conversions.
 * The methods convert yards to feet, feet to yards, meters to inches, inches to meters, and inches to centimeters.
 * Each method multiplies the input value by the conversion constant specified in the practice sheet and returns the result.
 * The main() method displays each converted measurement with its unit and closes the Scanner object.

 */

import java.util.Scanner;

public class UnitConverterLength {
    // Convert yards to feet
    public static double convertYardsToFeet(double yards) { return yards * 3; }

    // Convert feet to yards
    public static double convertFeetToYards(double feet) { return feet * 0.333333; }

    // Convert meters to inches
    public static double convertMetersToInches(double meters) { return meters * 39.3701; }

    // Convert inches to meters
    public static double convertInchesToMeters(double inches) { return inches * 0.0254; }

    // Convert inches to centimeters
    public static double convertInchesToCm(double inches) { return inches * 2.54; }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter yards: ");
        double yards = sc.nextDouble();
        System.out.print("Enter feet: ");
        double feet = sc.nextDouble();
        System.out.print("Enter meters: ");
        double meters = sc.nextDouble();
        System.out.print("Enter inches for meter conversion: ");
        double inches = sc.nextDouble();
        System.out.print("Enter inches for centimeter conversion: ");
        double inchesCm = sc.nextDouble();

        // Display the converted values
        System.out.println("Yards to feet: " + convertYardsToFeet(yards));
        System.out.println("Feet to yards: " + convertFeetToYards(feet));
        System.out.println("Meters to inches: " + convertMetersToInches(meters));
        System.out.println("Inches to meters: " + convertInchesToMeters(inches));
        System.out.println("Inches to centimeters: " + convertInchesToCm(inchesCm));
        sc.close();
    }
}
