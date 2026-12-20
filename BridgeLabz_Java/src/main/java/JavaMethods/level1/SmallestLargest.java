package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: SmallestLargest
 *
 * Explanation:
 * This program takes three integer values as input from the user and stores them in separate variables.
 * It passes all three values to the findSmallestAndLargest() method, which compares the numbers to identify the minimum and maximum.
 * The method stores the smallest and largest values in an integer array and returns that array to the main() method.
 * The program accesses the two array positions, displays both results, and closes the Scanner object.

 */

import java.util.Scanner;
public class SmallestLargest {
    // Find the smallest and largest of three numbers
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = Math.min(number1, Math.min(number2, number3));
        int largest = Math.max(number1, Math.max(number2, number3));
        return new int[]{smallest, largest};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take three numbers as input
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        // Display the smallest and largest values
        int[] result = findSmallestAndLargest(a, b, c);
        System.out.println("Smallest: " + result[0]);
        System.out.println("Largest: " + result[1]);
        sc.close();
    }
}
