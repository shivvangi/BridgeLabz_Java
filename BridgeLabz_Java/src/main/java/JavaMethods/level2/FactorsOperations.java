package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: FactorsOperations
 *
 * Explanation:
 * This program takes an integer number from the user and passes it to a method that finds all of its factors.
 * The factor method first counts how many values divide the number exactly so that an array of the required size can be created.
 * A second loop finds each factor and stores it in the array, which is returned to the main() method.
 * Other methods traverse the factors array to calculate the sum, product, and sum of the squares using Math.pow().
 * The main() method displays the factors and all calculated results, then closes the Scanner object.

 */

import java.util.Scanner;

public class FactorsOperations {
    // Find and return all factors of a number
    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) count++;
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) factors[index++] = i;
        }
        return factors;
    }

    // Find the sum of the factors
    public static int sumFactors(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length; i++) sum += factors[i];
        return sum;
    }

    // Find the product of the factors
    public static long productFactors(int[] factors) {
        long product = 1;
        for (int i = 0; i < factors.length; i++) product *= factors[i];
        return product;
    }

    // Find the sum of squares of the factors
    public static double sumSquareFactors(int[] factors) {
        double sum = 0;
        for (int i = 0; i < factors.length; i++) sum += Math.pow(factors[i], 2);
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        // Validate the input number
        if (number <= 0) {
            System.err.println("Invalid number.");
            sc.close();
            return;
        }

        // Calculate and display the factors and their operations
        int[] factors = findFactors(number);
        System.out.print("Factors: ");
        for (int i = 0; i < factors.length; i++) System.out.print(factors[i] + " ");
        System.out.println("\nSum: " + sumFactors(factors));
        System.out.println("Product: " + productFactors(factors));
        System.out.println("Sum of squares: " + sumSquareFactors(factors));
        sc.close();
    }
}

