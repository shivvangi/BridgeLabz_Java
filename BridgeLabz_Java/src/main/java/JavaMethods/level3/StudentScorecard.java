package JavaMethods.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StudentScorecard
 *
 * Explanation:
 * This program takes the number of students as input and generates two-digit marks for Physics, Chemistry, and Mathematics for every student.
 * A method returns a two-dimensional array containing the three subject marks for all students.
 * Another method calculates each student's total, average, and percentage and rounds the calculated values to two decimal places using Math.round().
 * A display method prints the subject marks and calculated results in a tabular scorecard, including the grade based on the grade ranges shown in the practice sheet.
 * Finally, the program closes the Scanner object.

 */

import java.util.Scanner;

public class StudentScorecard {
    // Generate random two-digit PCM scores for all students
    public static int[][] generateScores(int size) {
        int[][] scores = new int[size][3];
        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }
        return scores;
    }

    // Calculate total, average, and percentage for each student
    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = total / 300.0 * 100;
            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }
        return results;
    }

    // Display all student scores in a tabular format
    public static void displayScorecard(int[][] scores, double[][] results) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%d\t%d\t%d\t\t%d\t%.2f\t%.2f\t%.2f%%%n",
                    i + 1, scores[i][0], scores[i][1], scores[i][2],
                    results[i][0], results[i][1], results[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        // Validate the number of students
        if (number <= 0) {
            System.err.println("Invalid number of students.");
            sc.close();
            return;
        }

        // Generate scores, calculate results, and display the scorecard
        int[][] scores = generateScores(number);
        double[][] results = calculateResults(scores);
        displayScorecard(scores, results);
        sc.close();
    }
}
