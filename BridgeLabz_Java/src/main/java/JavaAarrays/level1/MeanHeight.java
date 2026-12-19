package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: MeanHeight
 *
 * Explanation:
 * This program takes the heights of 11 students as input from the
 * user and stores them in a double array. It uses a for loop to
 * accept each student's height and simultaneously calculates the
 * sum of all the heights. After collecting all 11 heights, it
 * calculates the mean height by dividing the total sum by 11.
 * Finally, it displays the mean height and closes the Scanner object.
 */

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Declare a double array to store the heights of 11 students
        double[] height = new double[11];

        // Initialize the variable to calculate the sum of heights
        double sum = 0.0;

        // Use a for loop to take the heights of 11 students as input
        for(int i=0;i<11;i++){
            // Ask the user to enter the height
            System.out.println("Enter the height: ");
            // Store the entered height in the array
            height[i]= sc.nextDouble();
            // Add the current height to the total sum
            sum += height[i];
        }
        // Calculate and display the mean height
        System.out.println("Mean height is "+ (sum/11));
        // Close the Scanner object
        sc.close();
    }
}