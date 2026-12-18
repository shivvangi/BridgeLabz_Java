package JavaProgrammingElements.level2;
/*
12. Write a program to accept a weight in pounds and convert it into kilograms using the conversion factor specified in the exercise (1 pound = 2.2 kg).


Hint =>
1. Read the weight in pounds from the user.
2. Apply the exercise's stated conversion factor to calculate the kilogram value.
3. Display the weight in pounds and the calculated kilogram value.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class PoundsToKilograms {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take weight in pounds
        System.out.print("Enter weight in pounds: ");
        double weight = sc.nextDouble();

        // Convert pounds to kilograms using the PDF's stated factor
        double weightInKg = weight * 2.2;

        // Display weight in both units
        System.out.println("The weight of the person in pound is " +
                weight + " and in kg is " + weightInKg);

        // Release the input resource after all values have been processed.
        sc.close();
    }
}