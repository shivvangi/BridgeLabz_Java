
package JavaControlFlows.level2;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: calculatePercentage
 *
 * Explanation:
 * This program reads marks in Physics, Chemistry, and Maths
 * from the user and calculates their average. Based on the
 * average marks, it assigns a grade and displays the
 * corresponding remarks.
 */

import java.util.Scanner;

public class calculatePercentage {

    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Read Physics marks
        System.out.println("Enter the physics marks: ");
        int p = sc.nextInt();

        // Read Chemistry marks
        System.out.println("Enter the chemistry marks: ");
        int c = sc.nextInt();

        // Read Maths marks
        System.out.println("Enter the maths marks: ");
        int m = sc.nextInt();

        // Calculate the average marks of all three subjects
        int mark = (p + c + m) / 3;

        // Assign Grade A for average marks of 80 or above
        if (mark >= 80) {
            System.out.println("Marks: " + mark + "\nGrade: A\nRemarks: Level 4, above Agency-Normalize Standards.");
            // Assign Grade B for average marks between 70 and 79
        } else if (mark >= 70 && mark < 80) {
            System.out.println("Marks: " + mark + "\nGrade: B\nRemarks: Level 3, at Agency-Normalize Standards.");
            // Assign Grade C for average marks between 60 and 69
        } else if (mark >= 60 && mark < 70) {
            System.out.println("Marks: " + mark + "\nGrade: C\nRemarks: Level 2, below, but approaching Agency-Normalize Standards.");
            // Assign Grade D for average marks between 50 and 59
        } else if (mark >= 50 && mark < 60) {
            System.out.println("Marks: " + mark + "\nGrade: D\nRemarks: Level 1, well below Agency-Normalize Standards.");
            // Assign Grade E for average marks between 40 and 49
        } else if (mark >= 40 && mark < 50) {
            System.out.println("Marks: " + mark + "\nGrade: E\nRemarks: Level 1-, too below Agency-Normalize Standards.");
            // Assign remedial remarks for average marks between 0 and 39
        } else if (mark <= 39 && mark >= 0) {
            System.out.println("Marks: " + mark + "\nGrade: E\nRemarks: Remedial standards.");
            // Handle average marks outside the valid range
        } else {
            System.out.println("Invalid marks.");
        }
        // Close the Scanner stream
        sc.close();
    }
}
