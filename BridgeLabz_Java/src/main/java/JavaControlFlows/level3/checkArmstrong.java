
package JavaControlFlows.level3;

import java.util.Scanner;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: checkArmstrong
 *
 * Explanation:
 * This program checks whether a given number is an Armstrong number.
 * It extracts each digit, raises it to the power of 3, and adds
 * the results. It then compares the sum with the original number.
 */

public class checkArmstrong {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read the number from the user
        System.out.println("Enter the number: ");
        int a = sc.nextInt();

        // Initialize sum to store the sum of cubes of digits
        int sum = 0;

        // Store the original number for comparison
        int n = a;

        // Extract digits until the number becomes zero
        while (n != 0) {
            // Extract the last digit of the number
            int num = n % 10;
            // Calculate the cube of the digit and add it to sum
            sum += Math.pow(num, 3);
            // Remove the last digit from the number
            n /= 10;
        }
        // Compare the calculated sum with the original number
        if (sum == a)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not an Armstrong Number");
        // Close the Scanner stream
        sc.close();
    }
}

