package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: BMIMethods
 *
 * Explanation:
 * This program accepts the weight in kilograms and height in centimeters of each of 10 people and stores the values in a two-dimensional array.
 * A method converts each height from centimeters to meters and calculates BMI using weight divided by height squared.
 * Another method checks each BMI value against the status ranges shown in the practice sheet and returns a status array.
 * The main() method displays every person's height, weight, BMI, and corresponding status in a tabular format.
 * Finally, the program closes the Scanner object.

 */

import java.util.Scanner;

public class BMIMethods {
    // Calculate BMI and store it in the third column
    public static void calculateBMI(double[][] people) {
        for (int i = 0; i < people.length; i++) {
            double heightMeters = people[i][1] / 100.0;
            people[i][2] = people[i][0] / (heightMeters * heightMeters);
        }
    }

    // Determine the BMI status of every person
    public static String[] getBMIStatus(double[][] people) {
        String[] status = new String[people.length];
        for (int i = 0; i < people.length; i++) {
            double bmi = people[i][2];
            if (bmi <= 18.4) status[i] = "Underweight";
            else if (bmi <= 24.9) status[i] = "Normal";
            else if (bmi <= 39.9) status[i] = "Overweight";
            else status[i] = "Obese";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] people = new double[10][3];

        // Take weight and height input for all 10 people
        for (int i = 0; i < people.length; i++) {
            System.out.print("Enter weight in kg for person " + (i + 1) + ": ");
            people[i][0] = sc.nextDouble();
            System.out.print("Enter height in cm for person " + (i + 1) + ": ");
            people[i][1] = sc.nextDouble();

            // Validate positive weight and height
            if (people[i][0] <= 0 || people[i][1] <= 0) {
                System.out.println("Weight and height must be positive. Enter again.");
                i--;
            }
        }

        // Calculate BMI and get status
        calculateBMI(people);
        String[] status = getBMIStatus(people);

        // Display the BMI details
        System.out.println("\nHeight(cm)\tWeight(kg)\tBMI\tStatus");
        for (int i = 0; i < people.length; i++) {
            System.out.printf("%.2f\t\t%.2f\t\t%.2f\t%s%n",
                    people[i][1], people[i][0], people[i][2], status[i]);
        }
        sc.close();
    }
}
