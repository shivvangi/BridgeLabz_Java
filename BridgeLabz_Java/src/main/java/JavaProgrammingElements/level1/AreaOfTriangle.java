package JavaProgrammingElements.level1;
/*
12. Write a program to accept the base and height of a triangle and calculate its area using the formula area = (base * height) / 2.


Hint =>
1. Read the base and height of the triangle from the user.
2. Multiply the base by the height and divide the result by 2.
3. Display the area of the triangle and close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class AreaOfTriangle {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take the base and height of the triangle
        System.out.print("Enter the base of the triangle: ");
        double base = input.nextDouble();

        System.out.print("Enter the height of the triangle: ");
        double height = input.nextDouble();

        // Calculate area using (base * height) / 2
        double area = (base * height) / 2;

        System.out.println("Area of the triangle: " + area);

        // Release the input resource after all values have been processed.
        input.close();
    }
}