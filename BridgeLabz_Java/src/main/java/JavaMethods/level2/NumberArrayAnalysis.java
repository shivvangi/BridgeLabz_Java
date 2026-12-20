package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: NumberArrayAnalysis
 *
 * Explanation:
 * This program accepts five integer values from the user and stores them in an array.
 * It uses methods to determine whether each value is positive or negative and, for positive values, whether it is even or odd.
 * After processing all elements, it passes the first and last array values to a comparison method.
 * That method returns 1 when the first value is greater, 0 when both values are equal, and -1 when the first value is smaller.
 * The main() method displays the comparison result and closes the Scanner object.

 */

import java.util.Scanner;

public class NumberArrayAnalysis {
    // Check whether a number is positive
    public static boolean isPositive(int number) { return number >= 0; }

    // Check whether a number is even
    public static boolean isEven(int number) { return number % 2 == 0; }

    // Compare two numbers and return 1, 0, or -1
    public static int compare(int number1, int number2) {
        if (number1 > number2) return 1;
        if (number1 == number2) return 0;
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        // Take input for five numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        // Check the sign and parity of each number
        for (int i = 0; i < numbers.length; i++) {
            if (!isPositive(numbers[i])) {
                System.out.println(numbers[i] + " is negative.");
            } else {
                System.out.println(numbers[i] + " is positive and " +
                        (isEven(numbers[i]) ? "even." : "odd."));
            }
        }

        // Compare the first and last elements
        int result = compare(numbers[0], numbers[numbers.length - 1]);
        if (result == 1) System.out.println("First number is greater.");
        else if (result == 0) System.out.println("First and last numbers are equal.");
        else System.out.println("First number is less.");
        sc.close();
    }
}