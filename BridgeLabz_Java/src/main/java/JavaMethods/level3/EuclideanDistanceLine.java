package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: EuclideanDistanceLine
 *
 * Explanation:
 * This program takes the coordinates of two points, (x1, y1) and (x2, y2), as input from the user.
 * A method calculates the Euclidean distance by finding the square root of the sum of the squared differences between the coordinates.
 * Another method calculates the slope and y-intercept of the line passing through the two points and returns both values in an array.
 * The main() method displays the distance and the line equation using the returned values.
 * The program also handles the case where the two points form a vertical line and closes the Scanner object.

 */

import java.util.Scanner;

public class EuclideanDistanceLine {
    // Find the Euclidean distance between two points
    public static double findDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Find the slope and y-intercept of the line
    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        if (x2 == x1) return new double[]{Double.POSITIVE_INFINITY, x1};
        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;
        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 and y1: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        System.out.print("Enter x2 and y2: ");
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();

        // Calculate and display distance and line equation
        System.out.println("Distance: " + findDistance(x1, y1, x2, y2));
        double[] line = findLineEquation(x1, y1, x2, y2);
        if (Double.isInfinite(line[0])) System.out.println("Line equation: x = " + line[1]);
        else System.out.println("Line equation: y = " + line[0] + "x + " + line[1]);
        sc.close();
    }
}