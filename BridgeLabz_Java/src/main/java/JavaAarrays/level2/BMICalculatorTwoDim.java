package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: BMICalculatorTwoDimensionalArray
 *
 * Explanation:
 * This program stores each person's weight, height, and BMI in a 2D array.
 * It validates the weight and height, calculates BMI, and stores the
 * weight category in a separate String array. Finally, it displays
 * the height, weight, BMI, and status of every person.
 */

import java.util.Scanner;

public class BMICalculatorTwoDim {
    public static void main(String[] args) {
        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);
        // Take input for the number of persons
        System.out.print("Enter the number of persons: ");
        int number = sc.nextInt();

        // Validate the number of persons
        if (number <= 0) {
            System.err.println("Invalid number of persons.");
            sc.close();
            return;
        }
        // Declare a 2D array to store weight, height, and BMI
        double[][] personData = new double[number][3];

        // Declare an array to store the weight status of each person
        String[] weightStatus = new String[number];

        // Take weight and height input for each person
        for (int i = 0; i < number; i++) {
            // Ask the user to enter the weight
            System.out.print("Enter weight of person " + (i + 1) + " in kg: ");
            personData[i][0] = sc.nextDouble();
            // Validate the weight entered by the user
            if (personData[i][0] <= 0) {
                System.out.println("Invalid weight. Please enter again.");
                i--;
                continue;
            }
            // Ask the user to enter the height
            System.out.print("Enter height of person " + (i + 1) + " in meters: ");
            personData[i][1] = sc.nextDouble();
            // Validate the height entered by the user
            if (personData[i][1] <= 0) {
                System.out.println("Invalid height. Please enter again.");
                i--;
            }
        }
        // Calculate BMI and determine the weight status of each person
        for (int i = 0; i < number; i++) {
            // Calculate BMI and store it in the third column
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            // Determine the weight status using the lab sheet categories
            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        // Display the height, weight, BMI, and status of each person
        System.out.println("\nPerson Details:");
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Height: " + personData[i][1] + " m");
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }
        // Close the Scanner object
        sc.close();
    }
}
