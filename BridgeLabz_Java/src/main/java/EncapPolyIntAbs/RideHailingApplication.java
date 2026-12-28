
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: RideHailingApplication
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in a ride-hailing application.
 * Vehicle is an abstract class containing vehicleId,
 * driverName, and ratePerKm as private attributes.
 * It declares an abstract calculateFare() method and
 * provides a concrete getVehicleDetails() method.
 * Car, Bike, and Auto extend Vehicle and calculate fares
 * using different rates.
 * GPS is an interface that defines getCurrentLocation()
 * and updateLocation().
 * All vehicle subclasses implement the GPS interface.
 * The main() method calculates fares for different
 * vehicle types using an array of Vehicle references.
 */

interface GPS {

    // Declare GPS-related methods
    String getCurrentLocation();
    void updateLocation(String location);
}

abstract class Vehicle implements GPS {

    // Declare private vehicle attributes
    private int vehicleId;
    private String driverName;
    private double ratePerKm;

    // Store current GPS location
    private String currentLocation;

    // Create a constructor to initialize vehicle details
    public Vehicle(int vehicleId, String driverName,
                   double ratePerKm, String currentLocation) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        setRatePerKm(ratePerKm);
        this.currentLocation = currentLocation;
    }

    // Getter for vehicle ID
    public int getVehicleId() {
        return vehicleId;
    }

    // Getter for driver name
    public String getDriverName() {
        return driverName;
    }

    // Setter for driver name
    public void setDriverName(String driverName) {
        if (driverName != null && !driverName.trim().isEmpty()) {
            this.driverName = driverName;
        }
    }

    // Getter for rate per kilometer
    public double getRatePerKm() {
        return ratePerKm;
    }

    // Setter with rate validation
    public void setRatePerKm(double ratePerKm) {
        if (ratePerKm >= 0) {
            this.ratePerKm = ratePerKm;
        }
    }

    // Declare abstract method to calculate fare
    public abstract double calculateFare(double distance);

    // Display common vehicle details
    public void getVehicleDetails() {
        System.out.println("\nVehicle ID: " + vehicleId);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Rate Per KM: " + ratePerKm);
        System.out.println("Current Location: " + getCurrentLocation());
    }

    // Return current GPS location
    @Override
    public String getCurrentLocation() {
        return currentLocation;
    }

    // Update current GPS location
    @Override
    public void updateLocation(String location) {
        if (location != null && !location.trim().isEmpty()) {
            currentLocation = location;
            System.out.println("Location updated to: " + location);
        }
    }
}

class Car extends Vehicle {

    // Declare car-specific attribute
    private double convenienceCharge;

    // Create a constructor for Car
    public Car(int id, String driver, double rate, String location) {
        super(id, driver, rate, location);
        convenienceCharge = 30;
    }

    // Calculate car fare
    @Override
    public double calculateFare(double distance) {
        return distance > 0
                ? (getRatePerKm() * distance) + convenienceCharge
                : 0;
    }
}

class Bike extends Vehicle {

    // Create a constructor for Bike
    public Bike(int id, String driver, double rate, String location) {
        super(id, driver, rate, location);
    }

    // Calculate bike fare
    @Override
    public double calculateFare(double distance) {
        return distance > 0 ? getRatePerKm() * distance : 0;
    }
}

class Auto extends Vehicle {

    // Declare auto-specific attribute
    private double baseFare;

    // Create a constructor for Auto
    public Auto(int id, String driver, double rate, String location) {
        super(id, driver, rate, location);
        baseFare = 20;
    }

    // Calculate auto fare
    @Override
    public double calculateFare(double distance) {
        return distance > 0
                ? (getRatePerKm() * distance) + baseFare
                : 0;
    }
}

public class RideHailingApplication {

    public static void main(String[] args) {

        // Create an array of Vehicle references
        Vehicle[] vehicles = new Vehicle[3];

        // Create different vehicle objects
        vehicles[0] = new Car(101, "Rahul", 15, "Chennai");
        vehicles[1] = new Bike(102, "Amit", 8, "Tambaram");
        vehicles[2] = new Auto(103, "Raj", 12, "Pallavaram");

        // Set travel distance
        double distance = 10;

        // Process all vehicles using polymorphism
        for (Vehicle vehicle : vehicles) {

            // Display vehicle information
            vehicle.getVehicleDetails();

            // Calculate fare based on actual vehicle type
            System.out.println("Travel Distance: " + distance + " km");
            System.out.println("Total Fare: " + vehicle.calculateFare(distance));

            // Demonstrate GPS location update
            vehicle.updateLocation("SRM University");
        }
    }
}
