package JavaProgrammingElements.level2;

import java.util.Scanner;

public class FahrenheitToCelsius {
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

        sc.close();
    }
}