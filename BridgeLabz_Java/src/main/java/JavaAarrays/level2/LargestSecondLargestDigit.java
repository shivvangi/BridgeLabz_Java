package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: LargestSecondLargestDigit
 *
 * Explanation:
 * This program takes a non-negative number and stores its digits in an array
 * with an initial capacity of 10. It finds the largest and second largest
 * distinct digits by checking each stored digit. Finally, it displays
 * the largest and second largest digits, if both are available.
 */

import java.util.Scanner;

public class LargestSecondLargestDigit {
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

        // Declare the maximum array size and the index variable
        int maxDigit = 10;
        int index = 0;
        // Declare an array to store the digits of the number
        int[] digits = new int[maxDigit];

        // Store zero as a digit when the input number is zero
        if (number == 0) {
            digits[index++] = 0;
        }
        // Extract each digit and store it in the array
        while (number != 0) {
            // Stop storing digits if the array reaches its maximum capacity
            if (index == maxDigit) {
                break;
            }
            // Store the last digit in the array
            digits[index] = number % 10;
            // Remove the last digit from the number
            number /= 10;
            // Move to the next array position
            index++;
        }

        // Initialize variables to store the largest and second largest digits
        int largest = -1;
        int secondLargest = -1;

        // Find the largest and second largest distinct digits
        for (int i = 0; i < index; i++) {
            // Update the largest and second largest digits
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        // Display the largest and second largest digits
        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("Second largest distinct digit does not exist.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }
        // Close the Scanner object
        sc.close();
    }
}