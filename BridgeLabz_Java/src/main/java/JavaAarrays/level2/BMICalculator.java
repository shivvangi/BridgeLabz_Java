package JavaAarrays.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: BMICalculatorArrays
 *
 * Explanation:
 * This program accepts the weight and height of all team members.
 * It stores the values in separate arrays, calculates each person's BMI,
 * and determines the weight status using the categories in the lab sheet.
 * Finally, it displays the height, weight, BMI, and status of each person.
 */

import java.util.Scanner;

public class BMICalculator {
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
        // Declare arrays to store weight, height, BMI, and weight status
        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        // Take weight and height input for each person
        for (int i = 0; i < number; i++) {
            // Ask the user to enter the weight
            System.out.print("Enter weight of person " + (i + 1) + " in kg: ");
            weight[i] = sc.nextDouble();
            // Validate the weight entered by the user
            if (weight[i] <= 0) {
                System.out.println("Invalid weight. Please enter again.");
                i--;
                continue;
            }
            // Ask the user to enter the height
            System.out.print("Enter height of person " + (i + 1) + " in meters: ");
            height[i] = sc.nextDouble();
            // Validate the height entered by the user
            if (height[i] <= 0) {
                System.out.println("Invalid height. Please enter again.");
                i--;
            }
        }

        // Calculate BMI and determine the weight status of each person
        for (int i = 0; i < number; i++) {
            // Calculate BMI using weight in kilograms and height in meters
            bmi[i] = weight[i] / (height[i] * height[i]);
            // Determine the weight status using the lab sheet categories
            if (bmi[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        // Display the height, weight, BMI, and status of each person
        System.out.println("\nPerson Details:");
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Height: " + height[i] + " m");
            System.out.println("Weight: " + weight[i] + " kg");
            System.out.printf("BMI: %.2f%n", bmi[i]);
            System.out.println("Status: " + weightStatus[i]);
        }
        // Close the Scanner object
        sc.close();
    }
}
