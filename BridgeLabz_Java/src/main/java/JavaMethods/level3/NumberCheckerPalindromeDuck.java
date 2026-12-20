package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberCheckerPalindromeDuck
 *
 * Explanation:
 * This program accepts an integer and uses static methods to count its digits and store them in an array.
 * A method reverses the digit array, and another method compares the original and reversed arrays element by element.
 * The palindrome method uses this comparison to determine whether the number reads the same forward and backward.
 * A separate method checks the digit array for the duck-number condition described in the practice sheet.
 * The main() method displays both number-property results.

 */

import java.util.Scanner;
import java.util.Arrays;

public class NumberCheckerPalindromeDuck {
    // Count the digits in a number
    public static int countDigits(int number) {
        if (number == 0) return 1;
        int count = 0;
        while (number > 0) { count++; number /= 10; }
        return count;
    }

    // Store the digits in an array
    public static int[] getDigits(int number) {
        int[] digits = new int[countDigits(number)];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    // Reverse the digits array
    public static int[] reverseArray(int[] digits) {
        int[] reverse = new int[digits.length];
        for (int i = 0; i < digits.length; i++) reverse[i] = digits[digits.length - 1 - i];
        return reverse;
    }

    // Compare two arrays for equality
    public static boolean areEqual(int[] first, int[] second) {
        return Arrays.equals(first, second);
    }

    // Check whether the number is a palindrome
    public static boolean isPalindrome(int[] digits) {
        return areEqual(digits, reverseArray(digits));
    }

    // Check whether the number contains zero after its first digit
    public static boolean isDuck(int[] digits) {
        for (int i = 1; i < digits.length; i++) if (digits[i] == 0) return true;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();
        if (number < 0) { System.err.println("Invalid number."); sc.close(); return; }

        // Display the original and reversed digits and check properties
        int[] digits = getDigits(number);
        int[] reversed = reverseArray(digits);
        System.out.println("Digits: " + Arrays.toString(digits));
        System.out.println("Reversed digits: " + Arrays.toString(reversed));
        System.out.println("Palindrome: " + isPalindrome(digits));
        System.out.println("Duck number: " + isDuck(digits));
        sc.close();
    }
}