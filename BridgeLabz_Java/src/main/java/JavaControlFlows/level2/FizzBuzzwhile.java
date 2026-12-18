
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: FizzBuzzwhile
 *
 * Explanation:
 * This program reads a non-negative integer from the user
 * and uses a while loop to iterate from 0 to the entered
 * number. It prints Fizz for multiples of 3, Buzz for
 * multiples of 5, FizzBuzz for multiples of 15, and the
 * number otherwise.
 */

import java.util.Scanner;

public class FizzBuzzwhile {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");
        int n = sc.nextInt();

        // Initialize counter to start iteration from 0
        int i = 0;

        // Check whether the entered number is non-negative
        if (n >= 0) {

            // Continue the loop until i becomes greater than n
            while (i <= n) {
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
                // Increment counter to move to the next number
                i++;
            }
        }
        // Close the Scanner stream
        sc.close();
    }
}
