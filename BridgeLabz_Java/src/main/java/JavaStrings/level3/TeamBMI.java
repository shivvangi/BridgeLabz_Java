package JavaStrings.level3;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: TeamBMI
 *
 * Explanation:
 * This program calculates the Body Mass Index (BMI) and status of 10 people in a team.
 * It first accepts each person's weight in kilograms and height in centimeters and stores them in a two-dimensional double array with weight in column zero and height in column one.
 * The main() method validates that both measurements are positive and repeats the current person's input when an invalid value is entered.
 * The calculateBMIStatus() method converts height from centimeters to meters, calculates BMI using weight divided by height squared, and determines the person's status.
 * The createBMIReport() method processes every row of the input array and creates a two-dimensional String array containing height, weight, BMI, and status.
 * The displayReport() method prints all four details for every person in a table, and the main() method closes the Scanner object.
 */

import java.util.Scanner;

public class TeamBMI {

    // Calculate BMI and return its status
    public static String[] calculateBMIStatus(double weight, double heightCm) {

        // Convert height from centimeters into meters
        double heightM = heightCm / 100.0;

        // Calculate BMI using weight divided by height squared
        double bmi = weight / (heightM * heightM);

        // Determine the BMI status using standard BMI categories
        String status;
        if (bmi < 18.5) status = "Underweight";
        else if (bmi < 25.0) status = "Normal";
        else if (bmi < 30.0) status = "Overweight";
        else status = "Obese";

        // Return BMI and status as strings
        return new String[]{String.valueOf(bmi), status};
    }

    // Process weight and height data for all team members
    public static String[][] createBMIReport(double[][] people) {
        String[][] report = new String[people.length][4];

        // Calculate and store the details for each person
        for (int i = 0; i < people.length; i++) {
            double weight = people[i][0];
            double height = people[i][1];
            String[] bmiData = calculateBMIStatus(weight, height);

            report[i][0] = String.valueOf(height);
            report[i][1] = String.valueOf(weight);
            report[i][2] = String.format("%.2f", Double.parseDouble(bmiData[0]));
            report[i][3] = bmiData[1];
        }
        return report;
    }

    // Display the BMI report in tabular format
    public static void displayReport(String[][] report) {
        System.out.printf("%-10s %-12s %-10s %s%n", "Person", "Height(cm)", "Weight(kg)", "BMI Status");
        for (int i = 0; i < report.length; i++) {
            System.out.printf("%-10d %-12s %-10s %-8s %s%n",
                    i + 1, report[i][0], report[i][1], report[i][2], report[i][3]);
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept the details of 10 people
        Scanner sc = new Scanner(System.in);

        // Create a two-dimensional array: column 0 = weight, column 1 = height
        double[][] people = new double[10][2];

        // Accept and validate the weight and height of every person
        for (int i = 0; i < people.length; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            people[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = sc.nextDouble();

            // Repeat the input when either measurement is not positive
            if (people[i][0] <= 0 || people[i][1] <= 0) {
                System.out.println("Weight and height must be positive. Enter the details again.");
                i--;
            }
        }

        // Calculate BMI information and display the report
        String[][] report = createBMIReport(people);
        displayReport(report);

        // Close the Scanner object
        sc.close();
    }
}