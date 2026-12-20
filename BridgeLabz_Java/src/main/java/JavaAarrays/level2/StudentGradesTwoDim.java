package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StudentGradesTwoDimensionalArray
 *
 * Explanation:
 * This program stores Physics, Chemistry, and Maths marks in a 2D array.
 * It validates the marks, calculates each student's percentage,
 * and assigns a grade using the lab sheet grading scale.
 * Finally, it displays the marks, percentage, and grade of every student.
 */

import java.util.Scanner;

public class StudentGradesTwoDim {
    public static void main(String[] args) {
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take input for the number of students
        System.out.print("Enter the number of students: ");
        int number = sc.nextInt();
        // Validate the number of students
        if (number <= 0) {
            System.err.println("Invalid number of students.");
            sc.close();
            return;
        }

        // Declare a 2D array to store Physics, Chemistry, and Maths marks
        double[][] marks = new double[number][3];

        // Declare arrays to store percentages and grades
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Take marks in all three subjects for each student
        for (int i = 0; i < number; i++) {
            // Take and validate Physics marks
            System.out.print("Enter Physics marks for student " + (i + 1) + ": ");
            marks[i][0] = sc.nextDouble();
            if (marks[i][0] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            // Take and validate Chemistry marks
            System.out.print("Enter Chemistry marks for student " + (i + 1) + ": ");
            marks[i][1] = sc.nextDouble();
            if (marks[i][1] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            // Take and validate Maths marks
            System.out.print("Enter Maths marks for student " + (i + 1) + ": ");
            marks[i][2] = sc.nextDouble();
            if (marks[i][2] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
            }
        }

        // Calculate percentage and grade for each student
        for (int i = 0; i < number; i++) {
            // Calculate percentage using the marks stored in the 2D array
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            // Assign grade according to the lab sheet grading scale
            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        // Display the marks, percentage, and grade of each student
        System.out.println("\nStudent Results:");
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));
            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }
        // Close the Scanner object
        sc.close();
    }
}
