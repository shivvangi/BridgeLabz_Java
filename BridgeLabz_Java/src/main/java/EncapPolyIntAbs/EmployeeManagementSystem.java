
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: EmployeeManagementSystem
 *
 * Explanation:
 * This program demonstrates encapsulation, abstraction,
 * interfaces, and polymorphism through an employee management system.
 * Employee is an abstract class containing employeeId, name,
 * and baseSalary as private attributes.
 * It contains an abstract calculateSalary() method and a
 * concrete displayDetails() method.
 * FullTimeEmployee and PartTimeEmployee extend Employee and
 * implement calculateSalary() differently.
 * Department is an interface that defines methods to assign
 * and retrieve department details.
 * The main() method stores different employee objects in an
 * Employee array and processes them using polymorphism.
 */

interface Department {

    // Declare methods to assign and retrieve department details
    void assignDepartment(String department);
    String getDepartmentDetails();
}

abstract class Employee implements Department {

    // Declare private employee attributes
    private int employeeId;
    private String name;
    private double baseSalary;
    private String department;

    // Create a constructor to initialize employee details
    public Employee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        setBaseSalary(baseSalary);
    }

    // Getter for employee ID
    public int getEmployeeId() {
        return employeeId;
    }

    // Getter for employee name
    public String getName() {
        return name;
    }

    // Setter for employee name
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    // Getter for base salary
    public double getBaseSalary() {
        return baseSalary;
    }

    // Setter with salary validation
    public void setBaseSalary(double baseSalary) {
        if (baseSalary >= 0) {
            this.baseSalary = baseSalary;
        }
    }

    // Implement assignDepartment() from Department
    @Override
    public void assignDepartment(String department) {
        this.department = department;
    }

    // Implement getDepartmentDetails() from Department
    @Override
    public String getDepartmentDetails() {
        return department;
    }

    // Declare an abstract method to calculate salary
    public abstract double calculateSalary();

    // Display common employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Department: " + department);
        System.out.println("Final Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {

    // Declare full-time employee-specific attribute
    private double bonus;

    // Create a constructor to initialize full-time employee details
    public FullTimeEmployee(int employeeId, String name,
                            double baseSalary, double bonus) {
        super(employeeId, name, baseSalary);
        this.bonus = bonus;
    }

    // Calculate full-time employee salary
    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class PartTimeEmployee extends Employee {

    // Declare part-time employee-specific attributes
    private int hoursWorked;
    private double hourlyRate;

    // Create a constructor to initialize part-time employee details
    public PartTimeEmployee(int employeeId, String name,
                            double baseSalary, int hoursWorked,
                            double hourlyRate) {
        super(employeeId, name, baseSalary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Calculate part-time employee salary
    @Override
    public double calculateSalary() {
        return getBaseSalary() + (hoursWorked * hourlyRate);
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        // Create an array of Employee references
        Employee[] employees = new Employee[2];

        // Create FullTimeEmployee and PartTimeEmployee objects
        employees[0] = new FullTimeEmployee(101, "Rahul", 50000, 10000);
        employees[1] = new PartTimeEmployee(102, "Shivangi", 10000, 40, 200);

        // Assign departments to employees
        employees[0].assignDepartment("Human Resources");
        employees[1].assignDepartment("Development");

        // Process employees using polymorphism
        for (Employee employee : employees) {
            System.out.println("\nEmployee Details:");
            employee.displayDetails();
        }
    }
}

