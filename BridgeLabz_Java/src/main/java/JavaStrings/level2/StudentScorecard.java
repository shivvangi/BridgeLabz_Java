package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StudentScorecard
 *
 * Explanation:
 * This program accepts the number of students and generates marks for Physics, Chemistry, and Mathematics.
 * The generateMarks() method creates a two-dimensional integer array with one row per student and three columns for the subject marks.
 * It fills each subject position with a random two-digit score from 0 to 99 using Math.random().
 * The calculateResults() method calculates each student's total, average, and percentage and rounds the average and percentage to two decimal places using Math.round().
 * The getGrade() method assigns grades according to the chart on page 6 of the Level 2 PDF: A for 80% and above, B for 70–79%, C for 60–69%, D for 50–59%, E for 40–49%, and R for 39% and below.
 * The displayScorecard() method prints each student's subject marks, total, average, percentage, and grade in a tabular format.
 * The main() method validates the student count, calls the methods, displays the scorecard, and closes the Scanner object.
 */

import java.util.Scanner;

public class StudentScorecard {

    // Generate random two-digit marks for Physics, Chemistry, and Mathematics
    public static int[][] generateMarks(int students) {
        int[][] marks = new int[students][3];

        // Generate marks from 0 to 99 for each subject
        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = (int) (Math.random() * 100);
            }
        }
        return marks;
    }

    // Calculate total, average, and percentage for each student
    public static double[][] calculateResults(int[][] marks) {
        double[][] results = new double[marks.length][3];

        // Add subject marks and calculate the average and percentage
        for (int i = 0; i < marks.length; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double average = total / 3.0;
            double percentage = total / 300.0 * 100;

            // Round average and percentage to two decimal places
            results[i][0] = total;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }
        return results;
    }

    // Assign a grade based on the percentage ranges in the PDF
    public static String getGrade(double percentage) {
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "R";
    }

    // Display marks, total, average, percentage, and grade
    public static void displayScorecard(int[][] marks, double[][] results) {
        System.out.printf("%-8s %8s %8s %8s %8s %10s %8s%n",
                "Student", "Physics", "Chemistry", "Maths", "Total", "Average", "Percent");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("%-8d %8d %8d %8d %8.0f %10.2f %7.2f%%%n",
                    i + 1, marks[i][0], marks[i][1], marks[i][2],
                    results[i][0], results[i][1], results[i][2]);
            System.out.println("Grade: " + getGrade(results[i][2]));
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take the number of students
        Scanner sc = new Scanner(System.in);

        // Accept the number of students
        System.out.print("Enter the number of students: ");
        int students = sc.nextInt();

        // Validate the number of students
        if (students <= 0) {
            System.out.println("Number of students must be positive.");
            sc.close();
            return;
        }

        // Generate marks and calculate each student's results
        int[][] marks = generateMarks(students);
        double[][] results = calculateResults(marks);

        // Display the complete scorecard
        displayScorecard(marks, results);

        // Close the Scanner object
        sc.close();
    }
}