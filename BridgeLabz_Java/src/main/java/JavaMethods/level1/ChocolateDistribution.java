package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: ChocolateDistribution
 *
 * Explanation:
 * This program takes the total number of chocolates and the number of children as input from the user.
 * It passes these values to the findRemainderAndQuotient() method to divide the chocolates equally among the children.
 * The method calculates the number of chocolates each child receives using integer division and the remaining chocolates using the modulus operator.
 * It returns both values in an integer array, which the main() method uses to display the distribution results.
 * Finally, the program closes the Scanner object.

 */

import java.util.Scanner;
public class ChocolateDistribution {
    // Find quotient and remainder for chocolate distribution
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        return new int[]{number / divisor, number % divisor};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take chocolates and children as input
        System.out.print("Enter number of chocolates: ");
        int chocolates = sc.nextInt();
        System.out.print("Enter number of children: ");
        int children = sc.nextInt();
        if (chocolates < 0 || children <= 0) {
            System.err.println("Enter non-negative chocolates and at least one child.");
        } else {
            // Display distribution and remaining chocolates
            int[] result = findRemainderAndQuotient(chocolates, children);
            System.out.println("Chocolates per child: " + result[0]);
            System.out.println("Remaining chocolates: " + result[1]);
        }
        sc.close();
    }
}