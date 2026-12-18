
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: checkPrime
 *
 * Explanation:
 * This program reads an integer from the user and checks
 * whether it is prime by testing divisibility using a for
 * loop. If a divisor is found, the number is marked as
 * non-prime and the loop is terminated.
 */

import java.util.Scanner;

public class checkPrime {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Assume the number is prime initially
        boolean isPrime = true;

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Check whether the number has any divisor between 2 and n/2
        for (int i = 2; i < n / 2; i++) {
            // Check whether the number is divisible by the current value of i
            if (n % i == 0) {
                isPrime = false;
                // Exit the loop once a divisor is found
                break;
            }
        }
        // Display whether the number is prime
        System.out.println(isPrime);
        // Close the Scanner stream
        sc.close();
    }
}
