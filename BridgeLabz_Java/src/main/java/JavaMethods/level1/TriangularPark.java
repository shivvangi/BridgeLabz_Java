package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: TriangularParkRounds
 *
 * Explanation:
 * This program takes the lengths of the three sides of a triangular park in meters as input from the user.
 * It passes the three side lengths to the calculateRounds() method, which adds them to calculate the perimeter of the park.
 * The method divides the required running distance of 5,000 meters by the perimeter to calculate the number of rounds.
 * It returns the calculated number of rounds to the main() method, which displays the result and closes the Scanner object.

 */

import java.util.Scanner;
public class TriangularPark {
    // Calculate rounds required to complete 5 km
    public static double calculateRounds(double a, double b, double c) {
        return 5000.0 / (a + b + c);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take the three sides in meters
        System.out.print("Enter three sides in meters: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
            System.err.println("Invalid triangle sides.");
        } else {
            // Display the number of rounds
            System.out.println("Rounds required: " + calculateRounds(a, b, c));
        }
        sc.close();
    }
}