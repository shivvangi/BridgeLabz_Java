package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: MultiplicationTable
 *
 * Explanation:
 * This program takes an integer as input from the user and creates
 * an integer array of size 10 to store its multiplication table.
 * It uses a for loop to calculate the first 10 multiples of the
 * entered number and stores them in the array. Another for loop
 * traverses the array and displays the multiplication table
 * from 1 to 10. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc =new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number: ");

        // Store the entered number
        int number=sc.nextInt();

        // Declare an integer array to store the multiplication table
        int[] arr = new int[10];

        // Calculate the first 10 multiples and store them in the array
        for (int i=0;i<10;i++){
            // Multiply the number by (i + 1) and store the result
            arr[i] = number*(i+1);
        }
        // Use another for loop to display the multiplication table
        for (int i=1;i<=10;i++){
            // Print each multiplication statement and its result
            System.out.println(number+" * "+i+" = "+arr[i-1]);
        }
        // Close the Scanner object
        sc.close();
    }
}