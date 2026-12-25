
package JavaConstructors.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Circle
 *
 * Explanation:
 * This program creates a Circle class with radius as its attribute.
 * It uses constructor chaining to initialize the radius with either
 * a default value or a value provided by the user.
 * The default constructor calls the parameterized constructor using
 * the this() keyword and initializes the radius with a default value.
 * A calculateArea() method calculates the area of the circle.
 * A displayDetails() method displays the radius and area.
 * The main() method creates Circle objects using both constructors
 * and displays their details. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Circle {

    // Declare a private attribute to store the radius
    private double radius;

    // Default constructor using constructor chaining
    public Circle() {
        this(1.0);
    }

    // Parameterized constructor to initialize the radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // Define a method to calculate the area of the circle
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Define a method to display circle details
    public void displayDetails() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Create a Circle object using the default constructor
        Circle circle1 = new Circle();

        System.out.println("Default Circle Details:");
        circle1.displayDetails();

        // Ask the user to enter the radius
        System.out.println("\nEnter the radius: ");
        double radius = sc.nextDouble();

        // Create a Circle object using the parameterized constructor
        Circle circle2 = new Circle(radius);

        // Display the user-provided circle details
        System.out.println("\nUser Provided Circle Details:");
        circle2.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}
