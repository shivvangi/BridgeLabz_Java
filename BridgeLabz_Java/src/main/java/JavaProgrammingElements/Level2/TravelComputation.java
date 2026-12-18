package JavaProgrammingElements.level2;
/*
8. Write a program to accept a traveller's name, starting city, intermediate city, destination city, distances for both journey segments, and travel times; then calculate total distance and total travel time.


Hint =>
1. Read the traveller's name and the three city names.
2. Read the distances for the starting-to-intermediate and intermediate-to-destination segments.
3. Read hours and minutes for each journey segment.
4. Add the segment distances to obtain total distance.
5. Convert each journey time into minutes, add them, and display the complete travel details.
6. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class TravelComputation {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take traveller's name and city details
        System.out.print("Enter traveller's name: ");
        String name = sc.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = sc.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = sc.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = sc.nextLine();

        // Take distances in miles
        System.out.print("Enter distance from starting city to intermediate city: ");
        double fromToVia = sc.nextDouble();

        System.out.print("Enter distance from intermediate city to destination: ");
        double viaToFinalCity = sc.nextDouble();

        // Take travel time for the first journey
        System.out.print("Enter first journey hours: ");
        int hours1 = sc.nextInt();

        System.out.print("Enter first journey minutes: ");
        int minutes1 = sc.nextInt();

        // Take travel time for the second journey
        System.out.print("Enter second journey hours: ");
        int hours2 = sc.nextInt();

        System.out.print("Enter second journey minutes: ");
        int minutes2 = sc.nextInt();

        // Calculate total distance
        double totalDistance = fromToVia + viaToFinalCity;

        // Convert both journey times into minutes
        int timeFromToVia = hours1 * 60 + minutes1;
        int timeViaToFinalCity = hours2 * 60 + minutes2;

        // Calculate total travel time
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Display complete travel details
        System.out.println("The Total Distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " miles and the Total Time taken is " +
                totalTime + " minutes");

        // Release the input resource after all values have been processed.
        sc.close();
    }
}