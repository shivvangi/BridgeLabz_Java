package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: OddEven
 *
 * Explanation:
 * This program takes a non-negative integer as input from the user
 * and separates all the natural numbers from 1 to the entered number
 * into two different arrays: one for odd numbers and another for
 * even numbers. It first calculates the required sizes of both
 * arrays based on whether the entered number is odd or even.
 * It then uses a for loop to identify and store odd and even
 * numbers in their respective arrays. Finally, it displays all
 * the odd numbers and even numbers separately. If the entered
 * number is negative, the program displays an error message and
 * terminates execution using System.exit(1).
 */

import java.util.Scanner;

public class OddEven {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");

        // Store the entered number
        int number = sc.nextInt();

        // Check whether the entered number is non-negative
        if(number>=0) {
            // Declare variables to store the sizes of odd and even arrays
            int o,e;
            // Calculate the sizes of odd and even arrays
            if(number%2==0){
                o =number/2;
                e=number/2;
            } else{
                o =number/2+1;
                e=number/2;
            }
            // Create separate arrays to store odd and even numbers
            int[] odd = new int[o];
            int[] even = new int[e];

            // Initialize index variables for both arrays
            int i = 0, j = 0;

            // Traverse numbers from 1 to the entered number
            for (int k = 1; k <= number; k++) {
                // Check whether the current number is even and store it
                if (k % 2 == 0) even[i++] = k;
                    // Otherwise, store the current number in the odd array
                else odd[j++] = k;
            }
            // Display the heading for odd numbers
            System.out.println("The odd number are: ");
            // Traverse and display all elements of the odd array
            for (int a = 0; a < o; a++) {
                System.out.println(odd[a]);
            }
            // Display the heading for even numbers
            System.out.println("The even number are: ");
            // Traverse and display all elements of the even array
            for (int a = 0; a < e ; a++) {
                System.out.println(even[a]);
            }
        } else{
            // Display an error message for negative numbers
            System.err.println("Not a Natural Number");
            // Terminate the program with an exit status of 1
            System.exit(1);
        }
        // Close the Scanner object
        sc.close();
    }
}