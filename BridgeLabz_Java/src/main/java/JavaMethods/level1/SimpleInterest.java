package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: SimpleInterest
 *
 * Explanation:
 * This program takes the principal amount, rate of interest, and time period as input from the user.
 * It stores these values in separate variables and passes them as arguments to the calculateSimpleInterest() method.
 * The method applies the simple interest formula by multiplying principal, rate, and time and dividing the result by 100.
 * It returns the calculated interest to the main() method, where the program displays the interest along with all three input values.
 * Finally, it closes the Scanner object used to accept input from the user.

 */

import java.util.Scanner;
public class SimpleInterest {
    // Calculate simple interest
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return principal * rate * time / 100;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take principal, rate, and time as input
        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();
        System.out.print("Enter rate: ");
        double rate = sc.nextDouble();
        System.out.print("Enter time: ");
        double time = sc.nextDouble();
        // Calculate and display simple interest
        double interest = calculateSimpleInterest(principal, rate, time);
        System.out.println("The Simple Interest is " + interest + " for Principal " + principal +
                ", Rate of Interest " + rate + " and Time " + time);
        sc.close();
    }
}