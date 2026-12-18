package JavaProgrammingElements.level2;
/*
1. Write a program to accept two integers and calculate their quotient and remainder using the division (/) and modulus (%) operators.


Hint =>
1. Read the two integers from the user.
2. Check that the second number is not zero before performing division.
3. Use / to calculate the quotient and % to calculate the remainder.
4. Display both results and close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class QuotientAndRemainder {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take two numbers as input
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();

        // Check whether division is possible
        if (number2 != 0) {
            int quotient = number1 / number2;
            int remainder = number1 % number2;

            System.out.println("The Quotient is " + quotient +
                    " and Remainder is " + remainder +
                    " of two numbers " + number1 + " and " + number2);
        } else {
            System.out.println("Division by zero is not possible.");
        }

        // Release the input resource after all values have been processed.
        sc.close();
    }
}