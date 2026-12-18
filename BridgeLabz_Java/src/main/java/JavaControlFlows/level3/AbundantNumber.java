
package JavaControlFlows.level3;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: AbundantNumber
 *
 * Explanation:
 * This program checks whether a number is an abundant number.
 * It calculates the sum of all positive factors excluding the
 * number itself and compares the sum with the original number.
 */

import java.util.Scanner;

public class AbundantNumber {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the number from the user
        System.out.println("Enter the Number: ");
        int number = sc.nextInt();

        // Initialize sum to store the sum of proper factors
        int sum = 0;

        // Check all numbers from 1 to number - 1
        for (int i = 1; i < number; i++) {
            // Check whether the current number is a factor
            if (number % i == 0)
                sum += i; // Add the factor to the sum
        }
        // Check whether the sum of proper factors exceeds the number
        if (sum > number)
            System.out.println("Abundant Number");
        else
            System.out.println("Not an Abundant Number");
        // Close the Scanner stream
        sc.close();
    }
}
