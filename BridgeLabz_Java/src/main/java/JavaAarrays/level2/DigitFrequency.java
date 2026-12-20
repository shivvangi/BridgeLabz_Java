package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: DigitFrequency
 *
 * Explanation:
 * This program takes a non-negative number and stores its digits in an array.
 * It uses a frequency array of size 10 to count how many times each digit
 * occurs in the number. Finally, it displays the frequency of every digit
 * that appears in the input number.
 */

import java.util.Scanner;

public class DigitFrequency {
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

        // Declare an array to store the digits
        int[] digits = new int[count];
        // Declare a frequency array to store the count of digits from 0 to 9
        int[] frequency = new int[10];
        // Extract the digits and store them in the digits array
        temp = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        // Count the frequency of each digit
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }
        // Display the frequency of each digit present in the number
        System.out.println("\nDigit Frequency:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " : " + frequency[i]);
            }
        }
        // Close the Scanner object
        sc.close();
    }
}
