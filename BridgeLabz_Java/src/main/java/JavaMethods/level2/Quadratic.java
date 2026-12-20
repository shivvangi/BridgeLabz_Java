package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: Quadratic
 *
 * Explanation:
 * This program takes the coefficients a, b, and c of a quadratic equation from the user.
 * It passes the coefficients to a method that calculates the discriminant and checks whether it is positive, zero, or negative.
 * For a positive discriminant, the method calculates and returns two real roots; for a zero discriminant, it returns the single repeated root.
 * When the discriminant is negative, the method returns an empty array because the equation has no real roots.
 * The main() method displays the available roots and closes the Scanner object.

 */

import java.util.Scanner;

public class Quadratic {
    // Find the real roots of a quadratic equation
    public static double[] findRoots(double a, double b, double c) {
        if (a == 0) return new double[0];

        // Use the standard discriminant for a quadratic equation
        double delta = Math.pow(b, 2) - 4 * a * c;

        if (delta > 0) {
            double[] roots = new double[2];
            roots[0] = (-b + Math.sqrt(delta)) / (2 * a);
            roots[1] = (-b - Math.sqrt(delta)) / (2 * a);
            return roots;
        } else if (delta == 0) {
            return new double[]{-b / (2 * a)};
        }
        return new double[0];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        // Calculate and display the roots
        double[] roots = findRoots(a, b, c);
        if (roots.length == 0) {
            System.out.println("No real roots, or the equation is not quadratic.");
        } else {
            for (int i = 0; i < roots.length; i++) {
                System.out.println("Root " + (i + 1) + ": " + roots[i]);
            }
        }
        sc.close();
    }
}
