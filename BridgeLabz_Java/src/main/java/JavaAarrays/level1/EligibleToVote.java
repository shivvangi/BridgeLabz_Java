package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: EligibleToVote
 *
 * Explanation:
 * This program takes the ages of 10 students as input from the user
 * and stores them in an integer array. It then uses a for loop to
 * traverse the array and checks whether each student's age is
 * greater than or equal to 18. If the condition is true, it displays
 * that the student is eligible to vote; otherwise, it displays that
 * the student is not eligible to vote.
 */

import java.util.Scanner;

public class EligibleToVote {
    public static void main(String[] args) {
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Declare an integer array to store the ages of 10 students
        int[] arr = new int[10];

        // Use a for loop to take the ages of 10 students as input
        for (int i = 1; i <= 10; i++) {
            // Ask the user to enter the age of the current student
            System.out.println("Enter the age of student " + i + ":");
            // Store the entered age in the array
            arr[i - 1] = sc.nextInt();
        }

        // Use another for loop to check the voting eligibility of each student
        for (int i = 0; i < 10; i++) {
            // Check whether the student's age is 18 or above
            if (arr[i] >= 18) {
                System.out.println("The student with the age " + arr[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + arr[i] + " cannot vote.");
            }
        }
        // Close the Scanner object
        sc.close();
    }
}