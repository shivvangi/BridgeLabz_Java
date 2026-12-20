package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: EmployeeBonus
 *
 * Explanation:
 * This program accepts the salary and years of service of 10 employees.
 * It calculates a 5% bonus for employees with more than 5 years of service
 * and a 2% bonus for the remaining employees. It then displays each
 * employee's bonus and new salary, along with the company totals.
 */

import java.util.Scanner;

public class BonusAmount {
    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Declare arrays to store employee salary and years of service
        double[] salary = new double[10];
        double[] years = new double[10];

        // Declare arrays to store bonus and new salary
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        // Initialize variables to calculate the totals
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Use a loop to take salary and years of service for 10 employees
        for (int i = 0; i < salary.length; i++) {
            // Ask the user to enter the employee salary
            System.out.print("Enter salary of employee " + (i + 1) + ": ");
            salary[i] = sc.nextDouble();
            // Validate the salary entered by the user
            if (salary[i] <= 0) {
                System.out.println("Invalid salary. Please enter again.");
                i--;
                continue;
            }
            // Ask the user to enter the years of service
            System.out.print("Enter years of service of employee " + (i + 1) + ": ");
            years[i] = sc.nextDouble();
            // Validate the years of service entered by the user
            if (years[i] < 0) {
                System.out.println("Invalid years of service. Please enter again.");
                i--;
            }
        }

        // Calculate bonus and new salary for each employee
        for (int i = 0; i < salary.length; i++) {
            // Calculate 5% bonus for service greater than 5 years, otherwise 2%
            if (years[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }
            // Calculate the new salary after adding the bonus
            newSalary[i] = salary[i] + bonus[i];
            // Add the current values to the total amounts
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }
        // Display the salary, bonus, and new salary of each employee
        System.out.println("\nEmployee Salary Details:");
        for (int i = 0; i < salary.length; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary: " + salary[i]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
        }
        // Display the total bonus, old salary, and new salary
        System.out.println("\nTotal Bonus: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);
        // Close the Scanner object
        sc.close();
    }
}