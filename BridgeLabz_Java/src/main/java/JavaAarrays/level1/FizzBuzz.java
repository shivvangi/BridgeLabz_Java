package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: FizzBuzz
 *
 * Explanation:
 * This program takes an integer as input from the user and creates
 * a String array of size n+1 to store the FizzBuzz sequence.
 * It checks each number from 0 to n using a for loop. If a number
 * is divisible by 3, it stores "Fizz"; if it is divisible by 5,
 * it stores "Buzz". Otherwise, it stores the number as a String.
 * The program then traverses the array and displays the elements
 * along with their respective positions.
 */

import java.util.Scanner;

public class FizzBuzz {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter the number:");

        // Store the entered number
        int n=sc.nextInt();

        // Declare a String array to store the FizzBuzz sequence
        String[] array = new String[n+1];

        // Check whether the entered number is non-negative
        if(n>=0){
            // Traverse numbers from 0 to n
            for(int i=0;i<=n;i++){
                // Check whether the number is divisible by 3 and is not zero
                if(i%3==0 && i!=0){
                    array[i]="Fizz";
                    // Check whether the number is divisible by 5 and is not zero
                } else if(i%5==0 && i!=0){
                    array[i]="Buzz";
                    // Check whether the number is divisible by both 3 and 5
                } else if(i%3==0 && i!=0){
                    array[i]="FizzBuzz";
                } else{
                    // Convert the number into a String and store it
                    array[i]=String.valueOf(i);
                }
            }
        }

        // Traverse the array and display the elements with their positions
        for(int i=0;i<n;i++){
            System.out.println("Position "+i+" = "+array[i]);
        }
        // Close the Scanner object
        sc.close();
    }
}