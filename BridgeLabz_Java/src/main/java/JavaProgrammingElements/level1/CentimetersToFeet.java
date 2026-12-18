package JavaProgrammingElements.level1;
/*
10. Write a program to accept a person's height in centimeters and convert it into feet and remaining inches using 1 foot = 12 inches and 1 inch = 2.54 cm.


Hint =>
1. Read the height in centimeters using a Scanner object.
2. Divide centimeters by 2.54 to convert the height into total inches.
3. Use division by 12 to find complete feet and modulus by 12 to find remaining inches.
4. Display the converted height and close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class CentimetersToFeet {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read height in centimeters
        System.out.print("Enter your height in centimeters: ");
        double heightInCm = input.nextDouble();

        // Convert centimeters into total inches
        double totalInches = heightInCm / 2.54;

        // Calculate complete feet and remaining inches
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        // Display the converted height
        System.out.println("Your height in cm is " + heightInCm
                + " while in feet is " + feet
                + " and remaining inches is " + inches);

        // Release the input resource after all values have been processed.
        input.close();
    }
}