package JavaProgrammingElements.level2;

import java.util.Scanner;

public class CelsiusToFahrenheit {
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

        sc.close();
    }
}