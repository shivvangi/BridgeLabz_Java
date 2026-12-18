
package JavaControlFlows.level3;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: calculator
 *
 * Explanation:
 * This program accepts two numbers and an arithmetic operator
 * from the user. It performs the corresponding arithmetic
 * operation using a switch statement and displays the result.
 */

import java.util.*;

public class calculator {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);
        // Read the first number
        System.out.println("Enter the first value: ");
        double first = sc.nextDouble();
        // Read the second number
        System.out.println("Enter the second value: ");
        double second = sc.nextDouble();
        // Read the arithmetic operator
        System.out.println("Enter the operator: ");
        String op = sc.next();

        // Perform the operation based on the entered operator
        switch (op) {

            case "+":
                // Add the two numbers
                System.out.println(first + second);
                break;

            case "-":
                // Subtract the second number from the first
                System.out.println(first - second);
                break;

            case "*":
                // Multiply the two numbers
                System.out.println(first * second);
                break;

            case "/":
                // Divide the first number by the second
                System.out.println(first / second);
                break;

            default:
                // Handle an invalid operator
                System.out.println("Invalid Operator");
                break;
        }
        // Close the Scanner stream
        sc.close();
    }
}

