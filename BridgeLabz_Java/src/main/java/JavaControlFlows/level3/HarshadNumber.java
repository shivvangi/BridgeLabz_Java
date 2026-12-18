
package JavaControlFlows.level3;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: HarshadNumber
 *
 * Explanation:
 * This program checks whether a number is a Harshad number.
 * It calculates the sum of its digits and checks whether
 * the original number is completely divisible by that sum.
 */

import java.util.Scanner;

public class HarshadNumber {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the number from the user
        System.out.println("Enter the number: ");
        int number = sc.nextInt();

        // Initialize sum to store the sum of digits
        int sum = 0;

        // Store the original number for divisibility checking
        int n = number;

        // Extract digits and calculate their sum
        while (number != 0) {
            // Extract the last digit and add it to sum
            sum += number % 10;
            // Remove the last digit from the number
            number /= 10;
        }
        // Check whether the original number is divisible by the digit sum
        if (n % sum == 0)
            System.out.println("Harshad Number");
        else
            System.out.println("Not a Harshad Number");
        // Close the Scanner stream
        sc.close();
    }
}
