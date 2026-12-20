package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: MaximumHandshakesMethod
 *
 * Explanation:
 * This program takes the total number of students as input from the user and stores it in a variable.
 * It passes the number of students to the calculateHandshakes() method, which applies the combination formula n * (n - 1) / 2.
 * The method returns the maximum number of possible handshakes, assuming each pair of students shakes hands exactly once.
 * The main() method displays the returned result and then closes the Scanner object.
 */

import java.util.Scanner;
public class MaximumHandshakesMethod {
    // Calculate the maximum number of handshakes
    public static long calculateHandshakes(int numberOfStudents) {
        return (long) numberOfStudents * (numberOfStudents - 1) / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take the number of students as input
        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();
        if (numberOfStudents < 0) {
            System.err.println("Number of students cannot be negative.");
        } else {
            // Display the calculated handshakes
            System.out.println("Maximum handshakes: " + calculateHandshakes(numberOfStudents));
        }
        sc.close();
    }
}