package JavaProgrammingElements.level2;
/*
2. Write a program to accept three integers a, b, and c, then evaluate a + b * c, a * b + c, c + a / b, and a % b + c while observing Java operator precedence.


Hint =>
1. Read integer values for a, b, and c.
2. Evaluate the four expressions using Java's operator precedence rules.
3. Display each expression and its calculated result.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class IntOperation {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take three integer inputs
        System.out.print("Enter a: ");
        int a = sc.nextInt();

        System.out.print("Enter b: ");
        int b = sc.nextInt();

        System.out.print("Enter c: ");
        int c = sc.nextInt();

        // Perform operations using Java operator precedence
        int result1 = a + b * c;
        int result2 = a * b + c;
        int result3 = c + a / b;
        int result4 = a % b + c;

        // Display all four results
        System.out.println("The results of Int Operations are:");
        System.out.println("a + b * c = " + result1);
        System.out.println("a * b + c = " + result2);
        System.out.println("c + a / b = " + result3);
        System.out.println("a % b + c = " + result4);

        // Release the input resource after all values have been processed.
        sc.close();
    }
}