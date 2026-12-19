package JavaAarrays.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: PositiveNegative
 *
 * Explanation:
 * This program takes five integers as input from the user and stores
 * them in an integer array. It then checks each element to determine
 * whether it is positive, negative, or zero. If the number is positive,
 * it further checks whether the number is even or odd. Finally, it
 * compares the first and last elements of the array and displays
 * whether the first element is greater than, smaller than, or equal
 * to the last element.
 */

import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args){
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Declare an integer array to store five numbers
        int[] arr = new int[5];

        // Use a for loop to take five numbers as input
        for(int i=0;i<5;i++){

            // Ask the user to enter a number
            System.out.println("Enter the number: ");

            // Store the entered number in the array
            arr[i] = sc.nextInt();
        }

        // Traverse the array to check the nature of each number
        for(int i=0;i<5;i++){
            // Check whether the number is positive
            if(arr[i]>0){
                // Check whether the positive number is even
                if(arr[i]%2==0){
                    System.out.println("The number "+arr[i]+" is positive and even.");
                } else{
                    // Display if the positive number is odd
                    System.out.println("The number "+arr[i]+" is positive and odd.");
                }
            } else if(arr[i]<0){
                // Display if the number is negative
                System.out.println("The number "+arr[i]+" is negative.");
            } else{
                // Display if the number is zero
                System.out.println("The number "+arr[i]+" is zero.");
            }
        }

        // Compare the first and last elements of the array
        if(arr[0]>arr[4]){
            // Display if the first element is greater than the last element
            System.out.println("The first element is greater than the last element.");
        } else if(arr[0]<arr[4]){
            // Display if the first element is smaller than the last element
            System.out.println("The first element is smaller than the last element.");
        } else{
            // Display if the first and last elements are equal
            System.out.println("The first element and the last element are equal.");
        }
        // Close the Scanner object
        sc.close();
    }
}