package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: RecursiveNaturalSum
 *
 * Explanation:
 * This program takes an integer n from the user and first checks whether it is a valid natural number.
 * It passes the value to a recursive method that adds n to the sum of the natural numbers up to n - 1, using a base case to stop recursion.
 * A separate method calculates the same sum using the formula n * (n + 1) / 2.
 * The main() method compares the recursive result with the formula result and displays both values and whether they match.
 * Finally, it closes the Scanner object.

 */

import java.util.Scanner;

public class RecursiveNaturalSum {
    // Find the sum of natural numbers using recursion
    public static long recursiveSum(int number) {
        if (number == 1) return 1;
        return number + recursiveSum(number - 1);
    }

    // Find the sum using the mathematical formula
    public static long formulaSum(int number) {
        return (long) number * (number + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        // Validate the input number
        if (number <= 0) {
            System.err.println("Invalid natural number.");
            sc.close();
            return;
        }

        // Calculate both sums and compare the results
        long recursiveResult = recursiveSum(number);
        long formulaResult = formulaSum(number);
        System.out.println("Sum using recursion: " + recursiveResult);
        System.out.println("Sum using formula: " + formulaResult);
        System.out.println("Both results are equal: " + (recursiveResult == formulaResult));
        sc.close();
    }
}
