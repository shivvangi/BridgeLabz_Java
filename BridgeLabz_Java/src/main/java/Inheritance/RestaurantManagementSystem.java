
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: RestaurantManagementSystem
 *
 * Explanation:
 * This program demonstrates hybrid inheritance using interfaces.
 * Person is the superclass containing name and id.
 * Worker is an interface that declares performDuties().
 * Chef and Waiter inherit from Person and implement Worker.
 * Chef provides an implementation for cooking duties.
 * Waiter provides an implementation for serving duties.
 * This combines class inheritance and interface implementation
 * to simulate multiple inheritance in Java.
 */

class Person {

    // Declare common person attributes
    protected String name;
    protected int id;

    // Create a constructor to initialize person details
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Display common person information
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

// Define an interface for worker duties
interface Worker {

    // Declare an abstract method for performing duties
    void performDuties();
}

class Chef extends Person implements Worker {

    // Declare chef-specific attribute
    private String specialization;

    // Create a constructor to initialize chef details
    public Chef(String name, int id, String specialization) {
        super(name, id);
        this.specialization = specialization;
    }

    // Implement performDuties() for Chef
    @Override
    public void performDuties() {
        System.out.println("Chef prepares food and manages the kitchen.");
    }

    // Display chef details
    public void displayChefDetails() {
        System.out.println("\nChef Details:");
        displayDetails();
        System.out.println("Specialization: " + specialization);
        performDuties();
    }
}

class Waiter extends Person implements Worker {

    // Declare waiter-specific attribute
    private int tablesAssigned;

    // Create a constructor to initialize waiter details
    public Waiter(String name, int id, int tablesAssigned) {
        super(name, id);
        this.tablesAssigned = tablesAssigned;
    }

    // Implement performDuties() for Waiter
    @Override
    public void performDuties() {
        System.out.println("Waiter takes orders and serves food.");
    }

    // Display waiter details
    public void displayWaiterDetails() {
        System.out.println("\nWaiter Details:");
        displayDetails();
        System.out.println("Tables Assigned: " + tablesAssigned);
        performDuties();
    }
}

public class RestaurantManagementSystem {

    public static void main(String[] args) {

        // Create a Chef object
        Chef chef = new Chef("Rahul", 101, "Italian Cuisine");

        // Create a Waiter object
        Waiter waiter = new Waiter("Shivangi", 102, 5);

        // Display chef information
        chef.displayChefDetails();

        // Display waiter information
        waiter.displayWaiterDetails();

        // Demonstrate polymorphism using Worker references
        System.out.println("\nWorker Duties:");

        Worker[] workers = {chef, waiter};

        // Call the appropriate implementation for each worker
        for (Worker worker : workers) {
            worker.performDuties();
        }
    }
}

