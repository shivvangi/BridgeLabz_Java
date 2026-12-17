package JavaProgrammingElements.level1;

import java.util.Scanner;

public class DistanceInFeetToYardAndMiles {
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

        input.close();
    }
}