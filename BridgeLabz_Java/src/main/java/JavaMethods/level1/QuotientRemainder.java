package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: QuotientRemainder
 *
 * Explanation:
 * This program takes an integer number and a divisor as input from the user.
 * It passes both values to the findRemainderAndQuotient() method, which uses the division operator to calculate the quotient.
 * The method also uses the modulus operator to calculate the remainder and stores both results in an integer array.
 * The main() method displays the quotient and remainder from the returned array and closes the Scanner object.

 */

import java.util.Scanner;
public class QuotientRemainder {
    // Find quotient and remainder
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        return new int[]{number / divisor, number % divisor};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take number and divisor as input
        System.out.print("Enter number and divisor: ");
        int number = sc.nextInt(), divisor = sc.nextInt();
        if (divisor == 0) System.err.println("Divisor cannot be zero.");
        else {
            // Display quotient and remainder
            int[] result = findRemainderAndQuotient(number, divisor);
            System.out.println("Quotient: " + result[0]);
            System.out.println("Remainder: " + result[1]);
        }
        sc.close();
    }
}