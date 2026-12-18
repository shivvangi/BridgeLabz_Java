package JavaProgrammingElements.level1;
/*
16. Write a program to calculate the maximum number of handshakes possible among N students, assuming each pair of students shakes hands exactly once.


Hint =>
1. Read the number of students from the user.
2. Apply the combination formula n * (n - 1) / 2 to calculate the number of unique pairs.
3. Display the maximum number of handshakes and close the Scanner resource.


* Author: Shivangi Singh
* Date: 16-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class MaximumNumberOfHandshakes {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the total number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        // Calculate maximum handshakes using n * (n - 1) / 2
        int maximumHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Display the maximum possible handshakes
        System.out.println("The maximum number of handshakes is "
                + maximumHandshakes);

        // Release the input resource after all values have been processed.
        input.close();
    }
}