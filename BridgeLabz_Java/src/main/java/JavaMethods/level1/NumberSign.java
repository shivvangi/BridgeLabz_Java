package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberSign
 *
 * Explanation:
 * This program takes an integer number as input from the user and passes it to the checkNumber() method.
 * The method checks whether the number is greater than zero, less than zero, or equal to zero.
 * It returns 1 for a positive number, -1 for a negative number, and 0 when the number is zero.
 * The main() method uses the returned value to display the correct category and then closes the Scanner object.

 */

import java.util.Scanner;
public class NumberSign {
    // Return 1, -1, or 0 based on the number sign
    public static int checkNumber(int number) {
        if (number > 0) return 1;
        if (number < 0) return -1;
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take an integer as input
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();
        // Display the number category
        int result = checkNumber(number);
        if (result == 1) System.out.println("Positive");
        else if (result == -1) System.out.println("Negative");
        else System.out.println("Zero");
        sc.close();
    }
}