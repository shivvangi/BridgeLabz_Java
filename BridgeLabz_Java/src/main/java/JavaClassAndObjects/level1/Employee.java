
package JavaClassObjects.level1;

/*
 * Author: Shivangi Singh
 * Date: December 16, 2026
 * Program: Employee
 *
 * Explanation:
 * This program creates an Employee class with name, id, and salary
 * as its attributes. It uses a constructor to initialize the employee
 * details provided by the user. A displayDetails() method is defined
 * to display the employee's name, ID, and salary.
 * The main() method takes employee details as input, creates an
 * Employee object, and calls the displayDetails() method to display
 * the information. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Employee {

    // Declare private attributes to store employee details
    private String name;
    private int id;
    private double salary;

    // Create a constructor to initialize employee attributes
    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Define a method to display employee details
    public void displayDetails() {
        System.out.println("Employee Details:");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter employee name
        System.out.println("Enter employee name: ");
        String name = sc.nextLine();

        // Ask the user to enter employee ID
        System.out.println("Enter employee ID: ");
        int id = sc.nextInt();

        // Ask the user to enter employee salary
        System.out.println("Enter employee salary: ");
        double salary = sc.nextDouble();

        // Create an Employee object using the entered details
        Employee employee = new Employee(name, id, salary);

        // Call the method to display employee details
        employee.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}
