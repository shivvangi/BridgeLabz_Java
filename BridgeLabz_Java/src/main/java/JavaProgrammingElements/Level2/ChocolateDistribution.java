package JavaProgrammingElements.level2;
/*
10. Write a program to divide N chocolates equally among M children and calculate how many chocolates each child receives and how many remain.


Hint =>
1. Read the number of chocolates and the number of children.
2. Check that the number of children is greater than zero before division.
3. Use integer division to calculate chocolates per child and modulus to calculate the remainder.
4. Display both quantities and close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class ChocolateDistribution {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take number of chocolates and children
        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = sc.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = sc.nextInt();

        // Check whether distribution is possible
        if (numberOfChildren > 0) {
            // Calculate chocolates received by each child
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;

            // Calculate remaining chocolates
            int remainingChocolates = numberOfChocolates % numberOfChildren;

            // Display the distribution
            System.out.println("The number of chocolates each child gets is " +
                    chocolatesPerChild +
                    " and the number of remaining chocolates are " +
                    remainingChocolates);
        } else {
            System.out.println("Number of children must be greater than zero.");
        }

        // Release the input resource after all values have been processed.
        sc.close();
    }
}