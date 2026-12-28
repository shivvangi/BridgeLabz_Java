
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: Employee
 *
 * Explanation:
 * This program creates an Employee class with name, id, and
 * designation as its attributes.
 * It uses a static variable companyName shared among all employees
 * and a static variable totalEmployees to count employees.
 * The static method displayTotalEmployees() displays the total
 * number of employees created.
 * The this keyword is used in the constructor to initialize
 * employee details.
 * The employee ID is declared as final so that it cannot be
 * modified after initialization.
 * The instanceof operator checks whether an object belongs
 * to the Employee class before displaying employee details.
 * The main() method creates Employee objects and demonstrates
 * static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class Employee {

    // Declare a static variable shared by all employees
    private static String companyName = "ABC Technologies";

    // Declare a static variable to count total employees
    private static int totalEmployees = 0;

    // Declare instance variables to store employee details
    private String name;
    private String designation;

    // Declare a final variable to store employee ID
    private final int id;

    // Create a constructor to initialize employee details
    public Employee(String name, int id, String designation) {

        // Use this keyword to initialize instance variables
        this.name = name;
        this.id = id;
        this.designation = designation;

        // Increment the total employee count
        totalEmployees++;
    }

    // Define a static method to display total employees
    public static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }

    // Define a method to display employee details
    public void displayDetails() {
        System.out.println("Company Name: " + companyName);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Designation: " + designation);
    }

    // Define a static method to check object type
    public static void checkEmployee(Object obj) {

        // Check whether the object belongs to Employee class
        if (obj instanceof Employee) {

            // Typecast the object into Employee
            Employee employee = (Employee) obj;

            // Display employee details
            employee.displayDetails();
        } else {
            System.out.println("Object is not an Employee.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take first employee name as input
        System.out.println("Enter first employee name: ");
        String name1 = sc.nextLine();

        // Take first employee ID as input
        System.out.println("Enter first employee ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        // Take first employee designation as input
        System.out.println("Enter first employee designation: ");
        String designation1 = sc.nextLine();

        // Create the first Employee object
        Employee employee1 = new Employee(name1, id1, designation1);

        // Take second employee name as input
        System.out.println("\nEnter second employee name: ");
        String name2 = sc.nextLine();

        // Take second employee ID as input
        System.out.println("Enter second employee ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        // Take second employee designation as input
        System.out.println("Enter second employee designation: ");
        String designation2 = sc.nextLine();

        // Create the second Employee object
        Employee employee2 = new Employee(name2, id2, designation2);

        // Display first employee details
        System.out.println("\nFirst Employee Details:");
        checkEmployee(employee1);

        // Display second employee details
        System.out.println("\nSecond Employee Details:");
        checkEmployee(employee2);

        // Display total number of employees
        System.out.println();
        Employee.displayTotalEmployees();

        // Close the Scanner object
        sc.close();
    }
}

