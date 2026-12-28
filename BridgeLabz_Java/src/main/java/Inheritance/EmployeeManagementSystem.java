
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: EmployeeManagementSystem
 *
 * Explanation:
 * This program demonstrates inheritance using an Employee hierarchy.
 * Employee is the superclass containing name, id, and salary.
 * Manager, Developer, and Intern are subclasses of Employee.
 * Each subclass contains an additional attribute specific to
 * its employee role.
 * Each subclass overrides displayDetails() to display its
 * inherited and unique attributes.
 * The main() method demonstrates polymorphism by storing
 * different employee objects in an Employee array.
 */

class Employee {

    // Declare common employee attributes
    protected String name;
    protected int id;
    protected double salary;

    // Create a constructor to initialize employee details
    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Display common employee details
    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {

    // Declare manager-specific attribute
    private int teamSize;

    // Create a constructor to initialize manager details
    public Manager(String name, int id, double salary, int teamSize) {
        super(name, id, salary);
        this.teamSize = teamSize;
    }

    // Override displayDetails() for Manager
    @Override
    public void displayDetails() {
        System.out.println("\nManager Details:");
        super.displayDetails();
        System.out.println("Team Size: " + teamSize);
    }
}

class Developer extends Employee {

    // Declare developer-specific attribute
    private String programmingLanguage;

    // Create a constructor to initialize developer details
    public Developer(String name, int id, double salary, String programmingLanguage) {
        super(name, id, salary);
        this.programmingLanguage = programmingLanguage;
    }

    // Override displayDetails() for Developer
    @Override
    public void displayDetails() {
        System.out.println("\nDeveloper Details:");
        super.displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class Intern extends Employee {

    // Declare intern-specific attribute
    private int internshipDuration;

    // Create a constructor to initialize intern details
    public Intern(String name, int id, double salary, int internshipDuration) {
        super(name, id, salary);
        this.internshipDuration = internshipDuration;
    }

    // Override displayDetails() for Intern
    @Override
    public void displayDetails() {
        System.out.println("\nIntern Details:");
        super.displayDetails();
        System.out.println("Internship Duration: " + internshipDuration + " months");
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        // Create an array of Employee references
        Employee[] employees = new Employee[3];

        // Create different employee objects
        employees[0] = new Manager("Amit", 101, 80000, 8);
        employees[1] = new Developer("Shivangi", 102, 60000, "Java");
        employees[2] = new Intern("Rahul", 103, 20000, 6);

        // Display details of all employees
        for (Employee employee : employees) {
            employee.displayDetails();
        }
    }
}

