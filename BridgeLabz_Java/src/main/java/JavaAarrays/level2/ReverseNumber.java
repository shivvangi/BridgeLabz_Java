package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: ReverseNumberUsingArray
 *
 * Explanation:
 * This program takes a non-negative number and counts its digits.
 * It stores the digits in an array and copies them into another array
 * in reverse order. Finally, it displays the reversed number.
 */

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take input for the number
        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();

        // Validate the number entered by the user
        if (number < 0) {
            System.err.println("Invalid number.");
            sc.close();
            return;
        }
        // Create a temporary variable to count the digits
        int temp = number;
        int count = 0;

        // Count the number of digits
        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp /= 10;
            }
        }
        // Declare arrays to store the digits and reversed digits
        int[] digits = new int[count];
        int[] reverseDigits = new int[count];

        // Extract the digits and store them in the array
        temp = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        // Copy the digits into the second array in reverse order
        for (int i = 0; i < digits.length; i++) {
            reverseDigits[i] = digits[digits.length - 1 - i];
        }
        // Display the number in reverse order
        System.out.print("Reversed number: ");
        for (int i = 0; i < reverseDigits.length; i++) {
            System.out.print(reverseDigits[i]);
        }
        System.out.println();
        // Close the Scanner object
        sc.close();
    }
}