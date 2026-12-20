package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StudentGradesArrays
 *
 * Explanation:
 * This program accepts Physics, Chemistry, and Maths marks for each student.
 * It calculates the percentage and assigns a grade using the lab sheet scale.
 * The marks, percentages, and grades are stored in separate arrays.
 * Finally, it displays the marks, percentage, and grade of every student.
 */

import java.util.Scanner;

public class StudentGrades {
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

        // Declare arrays to store subject marks, percentages, and grades
        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Take marks in all three subjects for each student
        for (int i = 0; i < number; i++) {
            // Ask the user to enter Physics marks
            System.out.print("Enter Physics marks for student " + (i + 1) + ": ");
            physics[i] = sc.nextDouble();
            // Validate Physics marks
            if (physics[i] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }

            // Ask the user to enter Chemistry marks
            System.out.print("Enter Chemistry marks for student " + (i + 1) + ": ");
            chemistry[i] = sc.nextDouble();
            // Validate Chemistry marks
            if (chemistry[i] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
                continue;
            }
            // Ask the user to enter Maths marks
            System.out.print("Enter Maths marks for student " + (i + 1) + ": ");
            maths[i] = sc.nextDouble();
            // Validate Maths marks
            if (maths[i] < 0) {
                System.out.println("Invalid marks. Please enter positive values.");
                i--;
            }
        }

        // Calculate percentage and grade for each student
        for (int i = 0; i < number; i++) {
            // Calculate percentage assuming each subject is out of 100
            percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3.0;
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
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.printf("Percentage: %.2f%%%n", percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }
        // Close the Scanner object
        sc.close();
    }
}