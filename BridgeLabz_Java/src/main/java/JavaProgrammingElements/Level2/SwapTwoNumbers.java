package JavaProgrammingElements.level2;
/*
7. Write a program to accept two numbers and swap their values using a temporary variable.


Hint =>
1. Read the first and second numbers from the user.
2. Store the first number in a temporary variable.
3. Assign the second number to the first and the temporary value to the second.
4. Display the swapped values and close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class SwapTwoNumbers {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take two numbers as input
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();

        // Store the first number temporarily
        int temp = number1;

        // Swap the two numbers
        number1 = number2;
        number2 = temp;

        // Display swapped numbers
        System.out.println("The swapped numbers are " +
                number1 + " and " + number2);

        // Release the input resource after all values have been processed.
        sc.close();
    }
}