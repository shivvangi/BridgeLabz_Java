package JavaProgrammingElements.level1;
/*
2. Write a program to calculate Sam's average percentage in Physics, Chemistry, and Mathematics using marks 94, 95, and 96 out of 100.


Hint =>
1. Store Sam's marks in Mathematics, Physics, and Chemistry.
2. Add the three marks and divide the total by 3 to calculate the average percentage.
3. Display the total and average marks.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class AverageMark {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read marks obtained in five subjects
        System.out.print("Enter marks for five subjects: ");

        double mark1 = input.nextDouble();
        double mark2 = input.nextDouble();
        double mark3 = input.nextDouble();
        double mark4 = input.nextDouble();
        double mark5 = input.nextDouble();

        // Add all marks to calculate the total
        double total = mark1 + mark2 + mark3 + mark4 + mark5;

        // Divide total marks by the number of subjects
        double average = total / 5;

        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + average);

        // Release the input resource after all values have been processed.
        input.close();
    }
}