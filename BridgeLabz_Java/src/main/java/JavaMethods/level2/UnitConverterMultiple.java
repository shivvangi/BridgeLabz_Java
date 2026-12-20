package JavaMethods.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: UnitConverterMultiple
 *
 * Explanation:
 * This program accepts values for temperature, weight, and volume and passes them to static conversion methods.
 * The methods convert Fahrenheit to Celsius and Celsius to Fahrenheit, pounds to kilograms and kilograms to pounds, and gallons to liters and liters to gallons.
 * Each conversion uses the exact conversion factor or formula given in the practice sheet and returns a double result.
 * The main() method displays the converted values with their corresponding units and closes the Scanner object.

 */

import java.util.Scanner;

public class UnitConverterMultiple {
    // Convert Fahrenheit to Celsius
    public static double convertFahrenheitToCelsius(double fahrenheit) { return (fahrenheit - 32) * 5 / 9; }

    // Convert Celsius to Fahrenheit
    public static double convertCelsiusToFahrenheit(double celsius) { return (celsius * 9 / 5) + 32; }

    // Convert pounds to kilograms
    public static double convertPoundsToKg(double pounds) { return pounds * 0.453592; }

    // Convert kilograms to pounds
    public static double convertKgToPounds(double kg) { return kg * 2.20462; }

    // Convert gallons to liters
    public static double convertGallonsToLiters(double gallons) { return gallons * 3.78541; }

    // Convert liters to gallons
    public static double convertLitersToGallons(double liters) { return liters * 0.264172; }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = sc.nextDouble();
        System.out.print("Enter Celsius: ");
        double celsius = sc.nextDouble();
        System.out.print("Enter pounds: ");
        double pounds = sc.nextDouble();
        System.out.print("Enter kilograms: ");
        double kg = sc.nextDouble();
        System.out.print("Enter gallons: ");
        double gallons = sc.nextDouble();
        System.out.print("Enter liters: ");
        double liters = sc.nextDouble();

        // Display the converted values
        System.out.println("Fahrenheit to Celsius: " + convertFahrenheitToCelsius(fahrenheit));
        System.out.println("Celsius to Fahrenheit: " + convertCelsiusToFahrenheit(celsius));
        System.out.println("Pounds to kilograms: " + convertPoundsToKg(pounds));
        System.out.println("Kilograms to pounds: " + convertKgToPounds(kg));
        System.out.println("Gallons to liters: " + convertGallonsToLiters(gallons));
        System.out.println("Liters to gallons: " + convertLitersToGallons(liters));
        sc.close();
    }
}