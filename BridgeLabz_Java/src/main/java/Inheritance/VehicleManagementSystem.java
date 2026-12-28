
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: VehicleManagementSystem
 *
 * Explanation:
 * This program demonstrates hybrid inheritance using interfaces.
 * Vehicle is the superclass containing maxSpeed and model.
 * ElectricVehicle and PetrolVehicle inherit from Vehicle.
 * Refuelable is an interface declaring the refuel() method.
 * PetrolVehicle implements the Refuelable interface.
 * ElectricVehicle provides a charge() method for charging
 * its battery.
 * This demonstrates how Java combines class inheritance
 * and interface implementation to provide multiple behaviors.
 */

class Vehicle {

    // Declare common vehicle attributes
    protected int maxSpeed;
    protected String model;

    // Create a constructor to initialize vehicle details
    public Vehicle(int maxSpeed, String model) {
        this.maxSpeed = maxSpeed;
        this.model = model;
    }

    // Display common vehicle information
    public void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Maximum Speed: " + maxSpeed + " km/h");
    }
}

// Define an interface for vehicles that can be refueled
interface Refuelable {

    // Declare a method to refuel the vehicle
    void refuel();
}

class ElectricVehicle extends Vehicle {

    // Declare electric vehicle-specific attribute
    private double batteryCapacity;

    // Create a constructor to initialize electric vehicle
    public ElectricVehicle(int maxSpeed, String model, double batteryCapacity) {
        super(maxSpeed, model);
        this.batteryCapacity = batteryCapacity;
    }

    // Define a method to charge the electric vehicle
    public void charge() {
        System.out.println("Electric vehicle is charging.");
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }

    // Display electric vehicle information
    public void displayElectricVehicle() {
        System.out.println("\nElectric Vehicle Details:");
        displayInfo();
        charge();
    }
}

class PetrolVehicle extends Vehicle implements Refuelable {

    // Declare petrol vehicle-specific attribute
    private double fuelCapacity;

    // Create a constructor to initialize petrol vehicle
    public PetrolVehicle(int maxSpeed, String model, double fuelCapacity) {
        super(maxSpeed, model);
        this.fuelCapacity = fuelCapacity;
    }

    // Implement refuel() method from Refuelable interface
    @Override
    public void refuel() {
        System.out.println("Petrol vehicle is being refueled.");
        System.out.println("Fuel Capacity: " + fuelCapacity + " litres");
    }

    // Display petrol vehicle information
    public void displayPetrolVehicle() {
        System.out.println("\nPetrol Vehicle Details:");
        displayInfo();
        refuel();
    }
}

public class VehicleManagementSystem {

    public static void main(String[] args) {

        // Create an ElectricVehicle object
        ElectricVehicle electricVehicle =
                new ElectricVehicle(180, "Tesla Model 3", 75);

        // Create a PetrolVehicle object
        PetrolVehicle petrolVehicle =
                new PetrolVehicle(200, "Honda City", 40);

        // Display electric vehicle details
        electricVehicle.displayElectricVehicle();

        // Display petrol vehicle details
        petrolVehicle.displayPetrolVehicle();

        // Demonstrate interface polymorphism
        System.out.println("\nRefuelable Vehicle:");

        Refuelable vehicle = petrolVehicle;
        vehicle.refuel();
    }
}
