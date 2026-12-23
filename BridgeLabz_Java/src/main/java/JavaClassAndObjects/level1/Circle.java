
package JavaClassObjects.level1;

/*
 * Author: Shivangi Singh
 * Date: December 16, 2026
 * Program: Circle
 *
 * Explanation:
 * This program creates a Circle class with radius as its attribute.
 * It uses a constructor to initialize the radius entered by the user.
 * Two methods are defined to calculate the area and circumference
 * of the circle using the mathematical formulas.
 * The displayDetails() method displays the radius, area, and
 * circumference of the circle.
 * The main() method takes the radius as input, creates a Circle
 * object, and calls the displayDetails() method. Finally, it closes
 * the Scanner object.
 */

import java.util.Scanner;

public class Circle {

    // Declare a private attribute to store the radius
    private double radius;

    // Create a constructor to initialize the radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // Define a method to calculate the area of the circle
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Define a method to calculate the circumference of the circle
    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    // Define a method to display circle details
    public void displayDetails() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
        System.out.println("Circumference: " + calculateCircumference());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the radius
        System.out.println("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        // Check whether the entered radius is valid
        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
        } else {

            // Create a Circle object using the entered radius
            Circle circle = new Circle(radius);

            // Call the method to display circle details
            circle.displayDetails();
        }

        // Close the Scanner object
        sc.close();
    }
}
