package JavaProgrammingElements.level1;
/*
5. Write a program to distribute 14 pens equally among 3 students and find the number of pens each student receives and the number of pens remaining.


Hint =>
1. Store the total number of pens and students.
2. Use integer division (/) to calculate the pens each student receives.
3. Use the modulus operator (%) to calculate the remaining pens.
4. Display the distributed and remaining quantities.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

// Class containing the solution for the documented practice problem.
public class PenDistribution {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {

        // Store the total number of pens and students
        int numberOfPens = 14;
        int numberOfStudents = 3;

        // Calculate pens each student receives using integer division
        int pensPerStudent = numberOfPens / numberOfStudents;

        // Calculate the remaining pens using modulus
        int remainingPens = numberOfPens % numberOfStudents;

        // Display the distribution details
        System.out.println("The pen per student is " + pensPerStudent
                + " and the remaining pens not distributed are "
                + remainingPens);
    }
}