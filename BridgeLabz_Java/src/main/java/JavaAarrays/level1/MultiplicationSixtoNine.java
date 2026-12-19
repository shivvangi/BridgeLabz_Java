package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: MultiplicationSixtoNine
 *
 * Explanation:
 * This program takes an integer as input from the user and checks
 * whether the entered number is between 6 and 9 (both inclusive).
 * If the number is within the specified range, it creates an integer
 * array of size 10 and uses a for loop to calculate and store the
 * first 10 multiples of the entered number. Another for loop
 * traverses the array and displays the multiplication table from
 * 1 to 10. If the entered number is outside the specified range,
 * the program displays an invalid number message and terminates
 * execution using System.exit(1). Finally, it closes the Scanner
 * object if execution reaches that statement.
 */

import java.util.Scanner;

public class MultiplicationSixtoNine {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc =new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");

        // Store the entered number
        int number=sc.nextInt();

        // Check whether the entered number is between 6 and 9
        if(number<=9 && number>=6){
            // Declare an integer array to store the multiplication table
            int[] arr = new int[10];
            // Calculate and store the first 10 multiples of the number
            for (int i = 0; i < 10; i++) {
                // Multiply the number by (i + 1) and store the result
                arr[i] = number * (i + 1);
            }
            // Traverse the array to display the multiplication table
            for (int i = 1; i <= 10; i++) {
                // Print the multiplication statement and its result
                System.out.println(number + " * " + i + " = " + arr[i - 1]);
            }
        } else {
            // Display an error message if the number is outside the range
            System.out.println("Invalid number");
            // Terminate the program with an exit status of 1
            System.exit(1);
        }

        // Close the Scanner object
        sc.close();
    }
}