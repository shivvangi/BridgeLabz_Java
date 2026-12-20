package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: TrigonometricFunctions
 *
 * Explanation:
 * This program takes an angle in degrees as input from the user and passes it to the calculateTrigonometricFunctions() method.
 * The method first converts the angle from degrees to radians because the Math trigonometric functions use radians.
 * It then calculates the sine, cosine, and tangent values using Math.sin(), Math.cos(), and Math.tan().
 * The method stores the three results in a double array and returns it to the main() method for display.
 * Finally, the program closes the Scanner object.

 */

import java.util.Scanner;
public class TrigonometricFunctions {
    // Calculate sine, cosine, and tangent of an angle
    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        return new double[]{Math.sin(radians), Math.cos(radians), Math.tan(radians)};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take angle in degrees as input
        System.out.print("Enter angle in degrees: ");
        double angle = sc.nextDouble();
        // Display trigonometric values
        double[] result = calculateTrigonometricFunctions(angle);
        System.out.println("Sine: " + result[0]);
        System.out.println("Cosine: " + result[1]);
        if (Math.abs(result[1]) < 1.0E-10) System.out.println("Tangent: Undefined");
        else System.out.println("Tangent: " + result[2]);
        sc.close();
    }
}
