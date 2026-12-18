package JavaProgrammingElements.level1;
/*
13. Write a program to accept the perimeter of a square and calculate the length of one side using perimeter = 4 * side.


Hint =>
1. Read the perimeter of the square from the user.
2. Divide the perimeter by 4 to calculate the length of one side.
3. Display the side length and close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class SideOfSquare {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the perimeter of the square
        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        // Calculate the side using perimeter / 4
        double side = perimeter / 4;

        // Display the calculated side
        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        // Release the input resource after all values have been processed.
        input.close();
    }
}