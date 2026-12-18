package JavaProgrammingElements.level2;
/*
11. Write a program to accept the principal amount, rate of interest, and time in years, then calculate simple interest using SI = (P * R * T) / 100.


Hint =>
1. Read the principal, rate of interest, and time from the user.
2. Multiply principal, rate, and time, then divide by 100 to calculate simple interest.
3. Display the simple interest and the input values.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class SimpleInterest {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take principal, rate and time as input
        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = sc.nextDouble();

        System.out.print("Enter time in years: ");
        double time = sc.nextDouble();

        // Calculate simple interest
        double simpleInterest = (principal * rate * time) / 100;

        // Display the calculated interest
        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);

        // Release the input resource after all values have been processed.
        sc.close();
    }
}