package JavaProgrammingElements.level2;
/*
6. Write a program to accept a person's salary and bonus, calculate the total income, and display the result.


Hint =>
1. Read the salary and bonus amounts from the user.
2. Add the salary and bonus to calculate the total income.
3. Display the salary, bonus, and total income.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class TotalIncome {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take salary and bonus as input
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        // Calculate total income
        double income = salary + bonus;

        // Display total income
        System.out.println("The salary is INR " + salary +
                " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + income);

        // Release the input resource after all values have been processed.
        sc.close();
    }
}