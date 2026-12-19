package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: storeMaximum
 *
 * Explanation:
 * This program takes decimal numbers as input from the user and
 * stores them in a double array of size 10. It uses a while loop
 * to continuously accept numbers until the user enters 0.0 or
 * the array reaches its maximum capacity of 10 elements. It then
 * uses an enhanced for loop to traverse the array and calculate
 * the sum of all stored elements. Finally, it displays the total
 * sum and closes the Scanner object.
 */

import java.util.Scanner;

public class storeMaximum {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Declare a double array to store a maximum of 10 numbers
        double[] arr = new double[10];

        // Initialize the index variable
        int i=0;

        // Initialize the variable to calculate the total sum
        double total=0.0;

        // Use an infinite while loop to continuously accept numbers
        while(true){
            // Ask the user to enter a number
            System.out.println("Enter the number:");
            // Store the entered number in the array
            arr[i] = sc.nextDouble();
            // Stop the loop if the user enters 0.0 or 10 numbers have been entered
            if(arr[i]==0.0 || i==9) break;
            // Increment the index to move to the next array position
            i++;
        }

        // Use an enhanced for loop to traverse the entire array
        for(double x:arr){
            // Add each array element to the total
            total+=x;
        }

        // Display the total sum of the array elements
        System.out.println("The total is "+total);
        // Close the Scanner object
        sc.close();
    }
}