
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: VehicleTransportSystem
 *
 * Explanation:
 * This program demonstrates inheritance and polymorphism
 * using a Vehicle hierarchy.
 * Vehicle is the superclass containing maxSpeed and fuelType.
 * Car, Truck, and Motorcycle inherit from Vehicle.
 * Each subclass contains an additional attribute.
 * Each subclass overrides displayInfo() to display its
 * specific vehicle information.
 * The main() method creates different vehicle objects and
 * stores them in a Vehicle array to demonstrate runtime
 * polymorphism.
 */

class Vehicle {

    // Declare common vehicle attributes
    protected int maxSpeed;
    protected String fuelType;

    // Create a constructor to initialize vehicle details
    public Vehicle(int maxSpeed, String fuelType) {
        this.maxSpeed = maxSpeed;
        this.fuelType = fuelType;
    }

    // Display common vehicle information
    public void displayInfo() {
        System.out.println("Maximum Speed: " + maxSpeed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Car extends Vehicle {

    // Declare car-specific attribute
    private int seatCapacity;

    // Create a constructor to initialize car details
    public Car(int maxSpeed, String fuelType, int seatCapacity) {
        super(maxSpeed, fuelType);
        this.seatCapacity = seatCapacity;
    }

    // Override displayInfo() for Car
    @Override
    public void displayInfo() {
        System.out.println("\nCar Details:");
        super.displayInfo();
        System.out.println("Seat Capacity: " + seatCapacity);
    }
}

class Truck extends Vehicle {

    // Declare truck-specific attribute
    private double loadCapacity;

    // Create a constructor to initialize truck details
    public Truck(int maxSpeed, String fuelType, double loadCapacity) {
        super(maxSpeed, fuelType);
        this.loadCapacity = loadCapacity;
    }

    // Override displayInfo() for Truck
    @Override
    public void displayInfo() {
        System.out.println("\nTruck Details:");
        super.displayInfo();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
}

class Motorcycle extends Vehicle {

    // Declare motorcycle-specific attribute
    private boolean hasSidecar;

    // Create a constructor to initialize motorcycle details
    public Motorcycle(int maxSpeed, String fuelType, boolean hasSidecar) {
        super(maxSpeed, fuelType);
        this.hasSidecar = hasSidecar;
    }

    // Override displayInfo() for Motorcycle
    @Override
    public void displayInfo() {
        System.out.println("\nMotorcycle Details:");
        super.displayInfo();
        System.out.println("Has Sidecar: " + hasSidecar);
    }
}

public class VehicleTransportSystem {

    public static void main(String[] args) {

        // Create an array of Vehicle references
        Vehicle[] vehicles = new Vehicle[3];

        // Store different subclass objects in the array
        vehicles[0] = new Car(180, "Petrol", 5);
        vehicles[1] = new Truck(120, "Diesel", 15.5);
        vehicles[2] = new Motorcycle(150, "Petrol", false);

        // Display information of all vehicles
        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
        }
    }
}

