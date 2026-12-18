
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: bmiCalculator
 *
 * Explanation:
 * This program reads the weight and height of a person from
 * the user, converts the height from centimeters to meters,
 * and calculates BMI using the formula weight / (height * height).
 * It then displays the BMI category based on the calculated value.
 */

import java.util.Scanner;

public class bmiCalculator {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter their weight
        System.out.println("Enter the weight: ");
        double w = sc.nextDouble();

        // Ask the user to enter their height in centimeters
        System.out.println("Enter the height: ");
        double h = sc.nextDouble();

        // Convert height from centimeters to meters
        h /= 100;

        // Calculate BMI using weight divided by square of height
        double bmi = w / (h * h);

        // Check whether BMI falls in the underweight range
        if (bmi <= 8.4) {
            System.out.println("BMI: " + bmi + "\nUnderweight");
            // Check whether BMI falls in the normal range
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            System.out.println("BMI: " + bmi + "\nNormal");
            // Check whether BMI falls in the overweight range
        } else if (bmi >= 5.0 && bmi <= 39.9) {
            System.out.println("BMI: " + bmi + "\nOverweight");
            // Check whether BMI is 40 or above
        } else if (bmi >= 40) {
            System.out.println("BMI: " + bmi + "\nObese");
        }
        // Close the Scanner stream
        sc.close();
    }
}
