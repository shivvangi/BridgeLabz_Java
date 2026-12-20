package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: CollinearPoints
 *
 * Explanation:
 * This program takes the coordinates of three points from the user and checks whether the points lie on one straight line.
 * One method compares the slopes formed by the three pairs of points, while another method calculates the area of the triangle formed by the points.
 * The points are collinear when the slopes are equal or, equivalently, when the triangle area is zero.
 * The main() method displays the result from both approaches and closes the Scanner object.

 */

import java.util.Scanner;

public class CollinearPoints {
    // Check collinearity using slopes with cross multiplication
    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2,
                                              double x3, double y3) {
        return (x2 - x1) * (y3 - y2) == (x3 - x2) * (y2 - y1);
    }

    // Check collinearity using the area of the triangle
    public static boolean areCollinearByArea(double x1, double y1, double x2, double y2,
                                             double x3, double y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return Math.abs(area) < 1.0E-9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 y1: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        System.out.print("Enter x2 y2: ");
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();
        System.out.print("Enter x3 y3: ");
        double x3 = sc.nextDouble(), y3 = sc.nextDouble();

        // Display collinearity results using both methods
        System.out.println("Collinear using slope: " +
                areCollinearBySlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Collinear using area: " +
                areCollinearByArea(x1, y1, x2, y2, x3, y3));
        sc.close();
    }
}