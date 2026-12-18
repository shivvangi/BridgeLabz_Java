package JavaProgrammingElements.level2;
/*
5. Write a program to accept a temperature in Fahrenheit and convert it into Celsius using C = (F - 32) * 5 / 9.


Hint =>
1. Read the temperature in Fahrenheit from the user.
2. Subtract 32 and multiply by 5.0 / 9.0 to calculate Celsius.
3. Display the temperature in Fahrenheit and its Celsius equivalent.
4. Close the Scanner resource.


* Author: Shivangi Singh
* Date: 17-12-2026
*/

import java.util.Scanner;

// Class containing the solution for the documented practice problem.
public class FahrenheitToCelsius {
    // Entry point: starts execution of this program.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take temperature in Fahrenheit
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        // Convert Fahrenheit to Celsius
        double celsiusResult = (fahrenheit - 32) * 5.0 / 9.0;

        // Display converted temperature
        System.out.println("The " + fahrenheit +
                " fahrenheit is " + celsiusResult + " celsius");

        // Release the input resource after all values have been processed.
        sc.close();
    }
}