package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: MaximumHandshakes
 *
 * Explanation:
 * This program takes the number of students as input from the user and stores it in the numberOfStudents variable.
 * It calculates the maximum possible handshakes directly in the main() method using the combination formula n * (n - 1) / 2.
 * The calculation counts every unique pair of students once, without counting the same handshake more than once.
 * Finally, it displays the maximum number of handshakes and closes the Scanner object.

 */

import java.util.Scanner;
public class MaximumHandshakes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take the number of students as input
        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();
        if (numberOfStudents < 0) {
            System.err.println("Number of students cannot be negative.");
        } else {
            // Calculate and display maximum handshakes
            long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / 2;
            System.out.println("Maximum handshakes: " + handshakes);
        }
        sc.close();
    }
}