
package JavaConstructors.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: CarRental
 *
 * Explanation:
 * This program creates a CarRental class with customerName,
 * carModel, and rentalDays as its attributes.
 * It uses a parameterized constructor to initialize the rental
 * details entered by the user.
 * A calculateTotalCost() method calculates the total rental cost
 * by multiplying the number of rental days by the daily rental rate.
 * A displayDetails() method displays the customer name, car model,
 * rental days, daily rate, and total rental cost.
 * The main() method takes rental details as input, creates a
 * CarRental object, and displays the rental information.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class CarRental {

    // Declare a constant to store the daily rental rate
    private static final double DAILY_RATE = 1500.0;

    // Declare private attributes to store rental details
    private String customerName;
    private String carModel;
    private int rentalDays;

    // Create a constructor to initialize rental attributes
    public CarRental(String customerName, String carModel, int rentalDays) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
    }

    // Define a method to calculate total rental cost
    public double calculateTotalCost() {
        return rentalDays * DAILY_RATE;
    }

    // Define a method to display car rental details
    public void displayDetails() {
        System.out.println("Car Rental Details:");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Car Model: " + carModel);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Daily Rental Rate: " + DAILY_RATE);
        System.out.println("Total Rental Cost: " + calculateTotalCost());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter customer name
        System.out.println("Enter customer name: ");
        String customerName = sc.nextLine();

        // Ask the user to enter car model
        System.out.println("Enter car model: ");
        String carModel = sc.nextLine();

        // Ask the user to enter number of rental days
        System.out.println("Enter number of rental days: ");
        int rentalDays = sc.nextInt();

        // Check whether the rental days are valid
        if (rentalDays <= 0) {
            System.out.println("Rental days must be greater than zero.");
        } else {

            // Create a CarRental object using the entered details
            CarRental rental = new CarRental(customerName, carModel, rentalDays);

            // Call the method to display rental details
            rental.displayDetails();
        }

        // Close the Scanner object
        sc.close();
    }
}

