
package JavaConstructors.level1.accessmodifiers;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Employee
 *
 * Explanation:
 * This program creates an Employee class with employeeID as
 * a public attribute, department as a protected attribute,
 * and salary as a private attribute.
 * It uses a constructor to initialize employee details.
 * A public setter method is implemented to modify the private
 * salary attribute, and a getter method is used to access it.
 * A Manager subclass is created to demonstrate how public and
 * protected attributes can be accessed through inheritance.
 * The main() method creates Employee and Manager objects,
 * displays employee details, modifies the salary, and
 * demonstrates the use of access modifiers.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Employee {

    // Declare a public attribute accessible from anywhere
    public int employeeID;

    // Declare a protected attribute accessible within the package and subclasses
    protected String department;

    // Declare a private attribute accessible only within Employee class
    private double salary;

    // Create a constructor to initialize employee details
    public Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        this.salary = salary;
    }

    // Define a public getter method to access private salary
    public double getSalary() {
        return salary;
    }

    // Define a public setter method to modify private salary
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative.");
        }
    }

    // Define a method to display employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + getSalary());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter employee ID
        System.out.println("Enter employee ID: ");
        int employeeID = sc.nextInt();
        sc.nextLine();

        // Ask the user to enter department
        System.out.println("Enter department: ");
        String department = sc.nextLine();

        // Ask the user to enter salary
        System.out.println("Enter salary: ");
        double salary = sc.nextDouble();

        // Check whether the entered salary is valid
        if (salary < 0) {
            System.out.println("Salary cannot be negative.");
            sc.close();
            return;
        }

        // Create an Employee object using the entered details
        Employee employee = new Employee(employeeID, department, salary);

        // Display original employee details
        System.out.println("\nEmployee Details:");
        employee.displayDetails();

        // Ask the user to enter updated salary
        System.out.println("\nEnter updated salary: ");
        double updatedSalary = sc.nextDouble();

        // Call the setter method to modify private salary
        employee.setSalary(updatedSalary);

        // Display updated employee details
        System.out.println("\nUpdated Employee Details:");
        employee.displayDetails();

        // Create a Manager object to demonstrate inheritance
        Manager manager = new Manager(employeeID, department, updatedSalary);

        // Display inherited public and protected attributes
        System.out.println("\nManager Details:");
        manager.displayManagerDetails();

        // Close the Scanner object
        sc.close();
    }
}

// Create a subclass to demonstrate public and protected member access
class Manager extends Employee {

    // Create a constructor to initialize manager details
    public Manager(int employeeID, String department, double salary) {
        super(employeeID, department, salary);
    }

    // Define a method to access inherited public and protected attributes
    public void displayManagerDetails() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + getSalary());
    }
}

