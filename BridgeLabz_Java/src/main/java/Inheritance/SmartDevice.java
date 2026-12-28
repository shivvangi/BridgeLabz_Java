
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: Device
 *
 * Explanation:
 * This program demonstrates single inheritance using smart devices.
 * Device is the superclass containing deviceId and status.
 * Thermostat is a subclass that inherits Device and adds
 * temperatureSetting.
 * The displayStatus() method displays device information
 * and the current temperature setting.
 * The super keyword initializes the superclass attributes.
 */

class SmartDevice {

    // Declare common device attributes
    protected String deviceId;
    protected String status;

    // Create a constructor to initialize device details
    public SmartDevice(String deviceId, String status) {
        this.deviceId = deviceId;
        this.status = status;
    }

    // Display common device details
    public void displayStatus() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Status: " + status);
    }
}

public class Thermostat extends SmartDevice {

    // Declare thermostat-specific attribute
    private double temperatureSetting;

    // Create a constructor to initialize thermostat details
    public Thermostat(String deviceId, String status, double temperatureSetting) {
        super(deviceId, status);
        this.temperatureSetting = temperatureSetting;
    }

    // Override displayStatus() to display thermostat information
    @Override
    public void displayStatus() {

        // Display inherited device information
        super.displayStatus();

        // Display thermostat temperature
        System.out.println("Temperature Setting: " + temperatureSetting + " °C");
    }

    public static void main(String[] args) {

        // Create a Thermostat object
        Thermostat thermostat = new Thermostat("TH101", "ON", 24.5);

        // Display thermostat status
        thermostat.displayStatus();
    }
}
