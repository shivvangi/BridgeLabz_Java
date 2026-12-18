package JavaProgrammingElements.level1;
/*
11. Write a program to accept two floating-point numbers and perform addition, subtraction, multiplication, and division.


Hint =>
1. Read the two numbers from the user using a Scanner object.
2. Calculate the sum, difference, and product using arithmetic operators.
3. Divide the first number by the second number to calculate the quotient.
4. Display the results of all four arithmetic operations and close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class BasicCalculator {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two floating-point numbers from the user
        System.out.print("Enter the first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = input.nextDouble();

        // Perform the four basic arithmetic operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;

        // Check for zero to avoid division by zero
        double division = number1 / number2;

        // Display all operation results
        System.out.println("The addition, subtraction, multiplication and division values of "
                + number1 + " and " + number2 + " are "
                + addition + ", " + subtraction + ", "
                + multiplication + " and " + division);

        // Release the input resource after all values have been processed.
        input.close();
    }
}