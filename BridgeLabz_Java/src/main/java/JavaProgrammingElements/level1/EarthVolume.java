package JavaProgrammingElements.level1;
/*
7. Write a program to calculate the volume of Earth in cubic kilometers and cubic miles using the sphere volume formula and Earth's radius of 6378 km.


Hint =>
1. Store Earth's radius in kilometers and obtain the value of pi.
2. Calculate the volume in cubic kilometers using (4/3) * pi * r^3.
3. Convert Earth's radius from kilometers to miles using the given conversion factor.
4. Calculate and display Earth's volume in cubic kilometers and cubic miles.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

// Class containing the solution for the documented practice problem.
public class EarthVolume {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {

        // Store Earth's radius in kilometers
        double radiusInKm = 6378;
        double pi = Math.PI;

        // Calculate Earth's volume using the sphere volume formula
        double volumeInKm = (4.0 / 3.0) * pi
                * radiusInKm * radiusInKm * radiusInKm;

        // Convert radius from kilometers to miles
        double radiusInMiles = radiusInKm / 1.6;

        // Calculate Earth's volume in cubic miles
        double volumeInMiles = (4.0 / 3.0) * pi
                * radiusInMiles * radiusInMiles * radiusInMiles;

        // Display both volume calculations
        System.out.println("The volume of earth in cubic kilometers is "
                + volumeInKm + " and cubic miles is " + volumeInMiles);
    }
}