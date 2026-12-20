package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NaturalNumberSum
 *
 * Explanation:
 * This program takes a positive integer n from the user and passes it to the calculateSum() method.
 * The method initializes a variable to store the running total and uses a loop to add every natural number from 1 through n.
 * After the loop finishes, the method returns the calculated sum to the main() method.
 * The program displays the sum and closes the Scanner object used to accept the input.

 */

import java.util.Scanner;
public class NaturalNumberSum {
    // Calculate the sum of n natural numbers using a loop
    public static long calculateSum(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take n as input
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();
        if (n < 1) System.err.println("Enter a positive natural number.");
        else {
            // Display the sum
            System.out.println("Sum: " + calculateSum(n));
        }
        sc.close();
    }
}