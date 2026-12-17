package JavaProgrammingElements.level2;

import java.util.Scanner;

public class AthleteRounds {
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

        sc.close();
    }
}