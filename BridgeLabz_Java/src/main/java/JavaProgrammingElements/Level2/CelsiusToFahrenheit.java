package JavaProgrammingElements.level2;
/*
4. Write a program to accept a temperature in Celsius and convert it into Fahrenheit using F = (C * 9 / 5) + 32.


Hint =>
1. Read the temperature in Celsius from the user.
2. Apply the Celsius-to-Fahrenheit conversion formula (C * 9 / 5) + 32.
3. Display the temperature in Celsius and its Fahrenheit equivalent.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class CelsiusToFahrenheit {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        // Convert Celsius to Fahrenheit
        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        // Display converted temperature
        System.out.println("The " + celsius +
                " celsius is " + fahrenheitResult + " fahrenheit");

        // Release the input resource after all values have been processed.
        sc.close();
    }
}