package JavaProgrammingElements.level1;

import java.util.Scanner;

public class KilometersToMiles {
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

        input.close();
    }
}