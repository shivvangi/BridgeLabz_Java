
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: VehicleRentalSystem
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in a vehicle rental system.
 * Vehicle is an abstract class containing vehicleNumber,
 * type, and rentalRate as private attributes.
 * Car, Bike, and Truck extend Vehicle and implement
 * calculateRentalCost() using different rental calculations.
 * Insurable is an interface that defines calculateInsurance()
 * and getInsuranceDetails().
 * Each vehicle subclass implements the Insurable interface.
 * Insurance policy numbers are private and accessed through
 * controlled methods.
 * The main() method processes different vehicles using
 * an array of Vehicle references.
 */

interface Insurable {

    // Declare methods for insurance calculation and details
    double calculateInsurance();
    String getInsuranceDetails();
}

abstract class Vehicle implements Insurable {

    // Declare private vehicle attributes
    private String vehicleNumber;
    private String type;
    private double rentalRate;

    // Declare private insurance policy number
    private String insurancePolicyNumber;

    // Create a constructor to initialize vehicle details
    public Vehicle(String vehicleNumber, String type,
                   double rentalRate, String insurancePolicyNumber) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        setRentalRate(rentalRate);
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    // Getter for vehicle number
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    // Getter for vehicle type
    public String getType() {
        return type;
    }

    // Getter for rental rate
    public double getRentalRate() {
        return rentalRate;
    }

    // Setter with rental rate validation
    public void setRentalRate(double rentalRate) {
        if (rentalRate >= 0) {
            this.rentalRate = rentalRate;
        }
    }

    // Getter for insurance policy number
    public String getInsurancePolicyNumber() {
        return insurancePolicyNumber;
    }

    // Declare abstract method to calculate rental cost
    public abstract double calculateRentalCost(int days);

    // Display common vehicle details
    public void displayDetails(int days) {
        System.out.println("\nVehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + type);
        System.out.println("Rental Cost: " + calculateRentalCost(days));
        System.out.println("Insurance Cost: " + calculateInsurance());
        System.out.println(getInsuranceDetails());
    }
}

class Car extends Vehicle {

    // Create a constructor for Car
    public Car(String number, double rate, String policy) {
        super(number, "Car", rate, policy);
    }

    // Calculate car rental cost with a 10% service charge
    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 1.10;
    }

    // Calculate car insurance
    @Override
    public double calculateInsurance() {
        return getRentalRate() * 0.15;
    }

    // Return car insurance details
    @Override
    public String getInsuranceDetails() {
        return "Car Policy: " + getInsurancePolicyNumber();
    }
}

class Bike extends Vehicle {

    // Create a constructor for Bike
    public Bike(String number, double rate, String policy) {
        super(number, "Bike", rate, policy);
    }

    // Calculate bike rental cost
    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    // Calculate bike insurance
    @Override
    public double calculateInsurance() {
        return getRentalRate() * 0.10;
    }

    // Return bike insurance details
    @Override
    public String getInsuranceDetails() {
        return "Bike Policy: " + getInsurancePolicyNumber();
    }
}

class Truck extends Vehicle {

    // Create a constructor for Truck
    public Truck(String number, double rate, String policy) {
        super(number, "Truck", rate, policy);
    }

    // Calculate truck rental cost with a 20% surcharge
    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 1.20;
    }

    // Calculate truck insurance
    @Override
    public double calculateInsurance() {
        return getRentalRate() * 0.20;
    }

    // Return truck insurance details
    @Override
    public String getInsuranceDetails() {
        return "Truck Policy: " + getInsurancePolicyNumber();
    }
}

public class VehicleRentalSystem {

    public static void main(String[] args) {

        // Create an array of Vehicle references
        Vehicle[] vehicles = new Vehicle[3];

        // Create different vehicle objects
        vehicles[0] = new Car("TN01AB1234", 2000, "CAR101");
        vehicles[1] = new Bike("TN02CD5678", 500, "BIKE102");
        vehicles[2] = new Truck("TN03EF9012", 4000, "TRUCK103");

        // Set rental duration
        int rentalDays = 3;

        // Calculate rental and insurance costs using polymorphism
        for (Vehicle vehicle : vehicles) {
            vehicle.displayDetails(rentalDays);
        }
    }
}
