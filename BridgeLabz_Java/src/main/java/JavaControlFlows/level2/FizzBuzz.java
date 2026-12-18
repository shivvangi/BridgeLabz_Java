
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: FizzBuzz
 *
 * Explanation:
 * This program reads a non-negative integer from the user
 * and iterates from 0 to the entered number. It prints Fizz
 * for multiples of 3, Buzz for multiples of 5, FizzBuzz
 * for multiples of 15, and the number otherwise.
 */

import java.util.Scanner;

public class FizzBuzz {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Check whether the entered number is non-negative
        if (n >= 0) {
            // Iterate from 0 up to the entered number
            for (int i = 0; i <= n; i++) {
                // Print Fizz for multiples of 3, excluding zero
                if (i % 3 == 0 && i != 0)
                    System.out.println("Fizz");
                    // Print Buzz for multiples of 5, excluding zero
                else if (i % 5 == 0 && i != 0)
                    System.out.println("Buzz");
                    // Print FizzBuzz for multiples of 15, excluding zero
                else if (i % 15 == 0 && i != 0)
                    System.out.println("FizzBuzz");
                    // Print the number if none of the conditions match
                else
                    System.out.println(i);
            }
        }
        // Close the Scanner stream
        sc.close();
    }
}
