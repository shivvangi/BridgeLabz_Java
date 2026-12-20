package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: YoungestTallestFriends
 *
 * Explanation:
 * This program accepts the ages and heights of Amar, Akbar, and Anthony.
 * It stores the values in separate arrays and finds the youngest friend
 * and the tallest friend by comparing the values in the arrays.
 * Finally, it displays the names and details of both friends.
 */

import java.util.Scanner;

public class YoungestTallestFriends {
    public static void main(String[] args) {
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Declare an array to store the names of the friends
        String[] names = {"Amar", "Akbar", "Anthony"};

        // Declare arrays to store the ages and heights of the friends
        int[] age = new int[names.length];
        double[] height = new double[names.length];

        // Use a loop to take the age and height of each friend
        for (int i = 0; i < names.length; i++) {
            // Ask the user to enter the age of the current friend
            System.out.print("Enter age of " + names[i] + ": ");
            age[i] = sc.nextInt();
            // Validate the age entered by the user
            if (age[i] <= 0) {
                System.out.println("Invalid age. Please enter again.");
                i--;
                continue;
            }
            // Ask the user to enter the height of the current friend
            System.out.print("Enter height of " + names[i] + " in cm: ");
            height[i] = sc.nextDouble();
            // Validate the height entered by the user
            if (height[i] <= 0) {
                System.out.println("Invalid height. Please enter again.");
                i--;
            }
        }

        // Initialize the indexes of the youngest and tallest friends
        int youngestIndex = 0;
        int tallestIndex = 0;

        // Compare ages and heights to find the youngest and tallest friends
        for (int i = 1; i < names.length; i++) {
            // Update the youngest friend's index if a lower age is found
            if (age[i] < age[youngestIndex]) {
                youngestIndex = i;
            }
            // Update the tallest friend's index if a greater height is found
            if (height[i] > height[tallestIndex]) {
                tallestIndex = i;
            }
        }
        // Display the youngest and tallest friends
        System.out.println("\nYoungest Friend: " + names[youngestIndex]);
        System.out.println("Age: " + age[youngestIndex]);

        System.out.println("\nTallest Friend: " + names[tallestIndex]);
        System.out.println("Height: " + height[tallestIndex] + " cm");
        // Close the Scanner object
        sc.close();
    }
}