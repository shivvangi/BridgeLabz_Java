package JavaProgrammingElements.level2;
/*
3. Write a program to accept three double values a, b, and c, then evaluate a + b * c, a * b + c, c + a / b, and a % b + c.


Hint =>
1. Read double values for a, b, and c.
2. Evaluate the four arithmetic expressions using Java's operator precedence rules.
3. Display each expression and its calculated result.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class DoubleOpt {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take three double inputs
        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        // Perform operations using double values
        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;

        // Display the results
        System.out.println("The results of Double Operations are:");
        System.out.println("a + b * c = " + result1);
        System.out.println("a * b + c = " + result2);
        System.out.println("c + a / b = " + result3);
        System.out.println("a % b + c = " + result4);

        // Release the input resource after all values have been processed.
        sc.close();
    }
}