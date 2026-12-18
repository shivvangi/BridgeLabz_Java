
package JavaControlFlows.level1;

/*
 * Author: Shivangi Singh
 * Date: December 18, 2026
 * Program: findBonus
 *
 * Explanation:
 * This program reads an employee's salary and years of service.
 * If the employee has more than 5 years of service, it calculates
 * a bonus of 5% of the salary. Otherwise, the bonus remains zero.
 * It then displays the bonus amount.
 */

import java.util.Scanner;

public class findBonus {
    public static void main(String[] args) {
        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter their salary
        System.out.println("Enter the Salary: ");
        int salary = sc.nextInt();

        // Ask the user to enter their years of service
        System.out.println("Enter the years of service: ");
        int years = sc.nextInt();

        // Initialize bonus to zero
        double bonus = 0.0;

        // Check whether the employee has more than 5 years of service
        if (years > 5) {
            // Calculate 5% of the employee's salary as bonus
            bonus = 0.05 * salary;
        }
        // Display the calculated bonus amount
        System.out.println("The bonus amount is: " + bonus);
        // Close the Scanner stream
        sc.close();
    }
}

