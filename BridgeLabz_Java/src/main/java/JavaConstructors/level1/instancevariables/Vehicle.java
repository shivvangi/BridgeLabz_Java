
package JavaConstructors.level1.instancevariables;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Vehicle
 *
 * Explanation:
 * This program creates a Vehicle class with ownerName and
 * vehicleType as instance variables and registrationFee as
 * a static class variable shared among all Vehicle objects.
 * The constructor initializes the owner and vehicle details.
 * An instance method displayVehicleDetails() displays the
 * owner name, vehicle type, and registration fee.
 * A static method updateRegistrationFee() updates the
 * registration fee for all vehicles.
 * The main() method creates multiple Vehicle objects, displays
 * their details, updates the registration fee, and displays
 * the updated information. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Vehicle {

    // Declare instance variables to store individual vehicle details
    private String ownerName;
    private String vehicleType;

    // Declare a static class variable shared by all Vehicle objects
    private static double registrationFee = 500.0;

    // Create a constructor to initialize vehicle details
    public Vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    // Define an instance method to display vehicle details
    public void displayVehicleDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Fee: " + registrationFee);
    }

    // Define a static method to update the registration fee
    public static void updateRegistrationFee(double newFee) {
        registrationFee = newFee;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first vehicle owner's name
        System.out.println("Enter first owner name: ");
        String ownerName1 = sc.nextLine();

        // Ask the user to enter the first vehicle type
        System.out.println("Enter first vehicle type: ");
        String vehicleType1 = sc.nextLine();

        // Create the first Vehicle object
        Vehicle vehicle1 = new Vehicle(ownerName1, vehicleType1);

        // Ask the user to enter the second vehicle owner's name
        System.out.println("\nEnter second owner name: ");
        String ownerName2 = sc.nextLine();

        // Ask the user to enter the second vehicle type
        System.out.println("Enter second vehicle type: ");
        String vehicleType2 = sc.nextLine();

        // Create the second Vehicle object
        Vehicle vehicle2 = new Vehicle(ownerName2, vehicleType2);

        // Display vehicle details before updating registration fee
        System.out.println("\nVehicle Details Before Update:");

        vehicle1.displayVehicleDetails();

        System.out.println();

        vehicle2.displayVehicleDetails();

        // Ask the user to enter the updated registration fee
        System.out.println("\nEnter new registration fee: ");
        double newFee = sc.nextDouble();

        // Call the static method to update registration fee
        Vehicle.updateRegistrationFee(newFee);

        // Display vehicle details after updating registration fee
        System.out.println("\nVehicle Details After Update:");

        vehicle1.displayVehicleDetails();

        System.out.println();

        vehicle2.displayVehicleDetails();

        // Close the Scanner object
        sc.close();
    }
}

