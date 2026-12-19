package JavaArrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: findFactors
 *
 * Explanation:
 * This program takes an integer as input from the user and finds
 * all the factors of the entered number. It initially creates an
 * integer array of size 10 to store the factors and uses a for loop
 * to check which numbers perfectly divide the entered number.
 * Whenever a factor is found, it is stored in the array. If the
 * array becomes full, its capacity is doubled by creating a new
 * temporary array and copying all the existing elements into it.
 * The new array is then assigned to the original array. Finally,
 * the program displays all the factors of the entered number and
 * closes the Scanner object.
 */

import java.util.Scanner;

public class findFactors {
    public static void main(String[] args) {
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter a number: ");

        // Store the entered number
        int number = sc.nextInt();

        // Initialize the maximum capacity of the factors array
        int maxFactor = 10;

        // Declare an integer array to store the factors
        int[] factors = new int[maxFactor];

        // Initialize the index to track the number of factors stored
        int index = 0;

        // Traverse numbers from 1 to the entered number
        for (int i = 1; i <= number; i++) {
            // Check whether the current number is a factor
            if (number % i == 0) {
                // Check whether the factors array has reached its maximum capacity
                if (index == maxFactor) {
                    // Double the capacity of the array
                    maxFactor = maxFactor * 2;
                    // Create a temporary array with the increased capacity
                    int[] temp = new int[maxFactor];
                    // Copy all existing factors into the temporary array
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    // Assign the temporary array back to the original array
                    factors = temp;
                }
                // Store the current factor in the array
                factors[index] = i;
                // Increment the index to move to the next position
                index++;
            }
        }
        // Display the heading for the factors
        System.out.println("Factors of " + number + " are:");
        // Traverse the array up to the number of factors stored
        for (int i = 0; i < index; i++) {
            // Print each factor
            System.out.print(factors[i] + " ");
        }
        // Close the Scanner object
        sc.close();
    }
}