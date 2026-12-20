package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberCheckerProperties
 *
 * Explanation:
 * This program accepts an integer and uses static utility methods to examine its digits.
 * A method counts the digits, and another extracts the digits into an array for further processing.
 * The program uses the digit array to check whether the number is a duck number and an Armstrong number.
 * Additional methods identify the largest and second-largest digits and the smallest and second-smallest digits, using the required integer limit values for initialization.
 * The main() method calls the methods and displays the results.

 */

import java.util.Scanner;

public class NumberCheckerProperties {
    // Count the digits in a number
    public static int countDigits(int number) {
        if (number == 0) return 1;
        int count = 0;
        while (number > 0) { count++; number /= 10; }
        return count;
    }

    // Store the digits in an array in their original order
    public static int[] getDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    // Check whether a number is a duck number (contains at least one zero)
    public static boolean isDuck(int[] digits) {
        for (int i = 1; i < digits.length; i++) if (digits[i] == 0) return true;
        return false;
    }

    // Check whether a number is an Armstrong number
    public static boolean isArmstrong(int number, int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) sum += (int) Math.pow(digits[i], digits.length);
        return sum == number;
    }

    // Find largest and second largest distinct digits
    public static int[] largestTwo(int[] digits) {
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int digit : digits) {
            if (digit > largest) { second = largest; largest = digit; }
            else if (digit < largest && digit > second) second = digit;
        }
        return new int[]{largest, second};
    }

    // Find smallest and second smallest distinct digits
    public static int[] smallestTwo(int[] digits) {
        int smallest = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int digit : digits) {
            if (digit < smallest) { second = smallest; smallest = digit; }
            else if (digit > smallest && digit < second) second = digit;
        }
        return new int[]{smallest, second};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();
        if (number < 0) { System.err.println("Invalid number."); sc.close(); return; }

        // Call utility methods and display the results
        int[] digits = getDigits(number);
        int[] largest = largestTwo(digits);
        int[] smallest = smallestTwo(digits);
        System.out.println("Digits: " + java.util.Arrays.toString(digits));
        System.out.println("Duck number: " + isDuck(digits));
        System.out.println("Armstrong number: " + isArmstrong(number, digits));
        System.out.println("Largest: " + largest[0]);
        System.out.println("Second largest: " + (largest[1] == Integer.MIN_VALUE ? "Not available" : largest[1]));
        System.out.println("Smallest: " + smallest[0]);
        System.out.println("Second smallest: " + (smallest[1] == Integer.MAX_VALUE ? "Not available" : smallest[1]));
        sc.close();
    }
}