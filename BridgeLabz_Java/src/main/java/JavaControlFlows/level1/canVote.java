
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: canVote
 *
 * Explanation:
 * This program reads a person's age from the user and checks
 * whether the person is eligible to vote. If the age is 18 or
 * above, it displays that the person can vote; otherwise, it
 * displays that the person cannot vote.
 */

import java.util.Scanner;

public class canVote {

    // Main method: Entry point of the program
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter their age
        System.out.println("Enter the age: ");
        int age = sc.nextInt();

        // Check whether the person's age is 18 or above
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close the Scanner stream
        sc.close();
    }
}
