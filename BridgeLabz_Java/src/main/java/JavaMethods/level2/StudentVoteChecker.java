package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StudentVoteChecker
 *
 * Explanation:
 * This program creates an integer array to store the ages of 10 students and accepts each student's age from the user.
 * For every age, it calls the canStudentVote() method, which first rejects negative ages and then checks whether the age is at least 18.
 * The method returns true when the student is eligible to vote and false otherwise.
 * The main() method displays the voting eligibility result for each student and closes the Scanner object.

 */

import java.util.Scanner;

public class StudentVoteChecker {
    // Check whether a student is eligible to vote
    public boolean canStudentVote(int age) {
        if (age < 0) return false;
        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentVoteChecker checker = new StudentVoteChecker();

        // Declare an array to store the ages of 10 students
        int[] ages = new int[10];

        // Take and validate the age of each student
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();
            if (ages[i] < 0) {
                System.out.println("Invalid age. Please enter again.");
                i--;
                continue;
            }

            // Display the voting eligibility
            System.out.println(checker.canStudentVote(ages[i]) ? "Can vote." : "Cannot vote.");
        }
        sc.close();
    }
}