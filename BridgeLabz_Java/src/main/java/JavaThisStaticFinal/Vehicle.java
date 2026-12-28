
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: Vehicle
 *
 * Explanation:
 * This program creates a Vehicle class with ownerName,
 * vehicleType, and registrationNumber as its attributes.
 * It uses a static variable registrationFee shared among all
 * vehicles and a static method updateRegistrationFee() to
 * modify the registration fee.
 * The this keyword is used in the constructor to initialize
 * vehicle details.
 * The registrationNumber is declared as final so that it
 * cannot be modified after initialization.
 * The instanceof operator checks whether an object belongs
 * to the Vehicle class before displaying its registration details.
 * The main() method creates Vehicle objects and demonstrates
 * static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class Vehicle {

    // Declare a static variable shared by all vehicles
    private static double registrationFee = 500.0;

    // Declare instance variables to store vehicle details
    private String ownerName;
    private String vehicleType;

    // Declare a final variable to store unique registration number
    private final String registrationNumber;

    // Create a constructor to initialize vehicle details
    public Vehicle(String ownerName, String vehicleType, String registrationNumber) {

        // Use this keyword to initialize instance variables
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }

    // Define a static method to update registration fee
    public static void updateRegistrationFee(double newFee) {

        // Check whether the new registration fee is valid
        if (newFee >= 0) {
            registrationFee = newFee;
            System.out.println("Registration fee updated successfully.");
        } else {
            System.out.println("Invalid registration fee.");
        }
    }

    // Define a method to display vehicle details
    public void displayDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Registration Fee: " + registrationFee);
    }

    // Define a static method to check object type
    public static void checkVehicle(Object obj) {

        // Check whether the object belongs to Vehicle class
        if (obj instanceof Vehicle) {

            // Typecast the object into Vehicle
            Vehicle vehicle = (Vehicle) obj;

            // Display vehicle details
            vehicle.displayDetails();
        } else {
            System.out.println("Object is not a Vehicle.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take first vehicle owner name as input
        System.out.println("Enter first owner name: ");
        String ownerName1 = sc.nextLine();

        // Take first vehicle type as input
        System.out.println("Enter first vehicle type: ");
        String vehicleType1 = sc.nextLine();

        // Take first registration number as input
        System.out.println("Enter first registration number: ");
        String registrationNumber1 = sc.nextLine();

        // Create the first Vehicle object
        Vehicle vehicle1 = new Vehicle(ownerName1, vehicleType1, registrationNumber1);

        // Take second vehicle owner name as input
        System.out.println("\nEnter second owner name: ");
        String ownerName2 = sc.nextLine();

        // Take second vehicle type as input
        System.out.println("Enter second vehicle type: ");
        String vehicleType2 = sc.nextLine();

        // Take second registration number as input
        System.out.println("Enter second registration number: ");
        String registrationNumber2 = sc.nextLine();

        // Create the second Vehicle object
        Vehicle vehicle2 = new Vehicle(ownerName2, vehicleType2, registrationNumber2);

        // Display first vehicle details
        System.out.println("\nFirst Vehicle Details:");
        checkVehicle(vehicle1);

        // Display second vehicle details
        System.out.println("\nSecond Vehicle Details:");
        checkVehicle(vehicle2);

        // Take updated registration fee as input
        System.out.println("\nEnter new registration fee: ");
        double newFee = sc.nextDouble();

        // Update the shared registration fee
        Vehicle.updateRegistrationFee(newFee);

        // Display updated vehicle details
        System.out.println("\nUpdated Vehicle Details:");

        checkVehicle(vehicle1);

        System.out.println();

        checkVehicle(vehicle2);

        // Close the Scanner object
        sc.close();
    }
}
