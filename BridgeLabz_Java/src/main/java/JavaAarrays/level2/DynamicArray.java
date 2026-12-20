package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: DynamicLargestSecondLargestDigit
 *
 * Explanation:
 * This program stores all digits of a non-negative number in an array.
 * Whenever the array becomes full, it increases the capacity by 10
 * and copies the existing digits into a new array. It then finds
 * and displays the largest and second largest distinct digits.
 */

import java.util.Scanner;

public class DynamicArray {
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
        // Declare the initial maximum size and index variable
        int maxDigit = 10;
        int index = 0;

        // Declare an array to store the digits
        int[] digits = new int[maxDigit];

        // Store zero as a digit when the input number is zero
        if (number == 0) {
            digits[index++] = 0;
        }
        // Extract and store all digits of the number
        while (number != 0) {
            // Increase the array size when it becomes full
            if (index == maxDigit) {
                // Increase the maximum capacity by 10
                maxDigit += 10;
                // Create a temporary array with the increased size
                int[] temp = new int[maxDigit];
                // Copy the existing digits into the temporary array
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                // Assign the temporary array back to digits
                digits = temp;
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