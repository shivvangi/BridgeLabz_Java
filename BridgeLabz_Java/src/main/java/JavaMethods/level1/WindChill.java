package JavaMethods.level1;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: WindChill
 *
 * Explanation:
 * This program takes the air temperature and wind speed as input from the user and stores both values as double variables.
 * It passes the values to the calculateWindChill() method, which applies the wind chill formula provided in the practice sheet.
 * The method calculates and returns the apparent temperature using the temperature and wind speed values.
 * The main() method displays the calculated wind chill temperature and closes the Scanner object.

 */

import java.util.Scanner;
public class WindChill {
    // Calculate wind chill temperature
    public static double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature +
                (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take temperature and wind speed as input
        System.out.print("Enter temperature in Fahrenheit: ");
        double temperature = sc.nextDouble();
        System.out.print("Enter wind speed in mph: ");
        double windSpeed = sc.nextDouble();
        if (temperature < -100 || temperature > 50 || windSpeed <= 3) {
            System.err.println("Temperature must be -100 to 50°F and wind speed must be above 3 mph.");
        } else {
            // Display calculated wind chill
            System.out.println("Wind chill: " + calculateWindChill(temperature, windSpeed) + "°F");
        }
        sc.close();
    }
}
