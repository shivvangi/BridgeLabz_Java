
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: Company
 *
 * Explanation:
 * This program demonstrates composition between Company,
 * Department, and Employee classes.
 * A Company contains multiple Department objects.
 * Each Department contains multiple Employee objects.
 * Departments are created and managed by the Company.
 * Employees are created and managed by their Department.
 * The addDepartment() method creates a department inside
 * the Company.
 * The addEmployee() method creates an employee inside
 * a Department.
 * The removeCompanyData() method clears all departments
 * and their employees to demonstrate the lifecycle relationship.
 * Java uses garbage collection to reclaim objects that are
 * no longer reachable.
 */

import java.util.ArrayList;

class Employee {

    // Declare employee name
    private String name;

    // Create a constructor to initialize employee
    public Employee(String name) {
        this.name = name;
    }

    // Display employee details
    public void displayEmployee() {
        System.out.println("Employee: " + name);
    }
}

class Department {

    // Declare department name
    private String departmentName;

    // Store employees belonging to this department
    private ArrayList<Employee> employees;

    // Create a constructor for department
    public Department(String departmentName) {
        this.departmentName = departmentName;
        employees = new ArrayList<>();
    }

    // Create and add an employee to this department
    public void addEmployee(String employeeName) {
        Employee employee = new Employee(employeeName);
        employees.add(employee);
    }

    // Display department and employee details
    public void displayDepartment() {
        System.out.println("\nDepartment: " + departmentName);

        // Display all employees in the department
        for (Employee employee : employees) {
            employee.displayEmployee();
        }
    }

    // Remove all employees from the department
    public void clearEmployees() {
        employees.clear();
    }
}

public class Company {

    // Declare company name
    private String companyName;

    // Store departments owned by the company
    private ArrayList<Department> departments;

    // Create a constructor to initialize company
    public Company(String companyName) {
        this.companyName = companyName;
        departments = new ArrayList<>();
    }

    // Create and add a department to the company
    public void addDepartment(String departmentName) {
        Department department = new Department(departmentName);
        departments.add(department);
    }

    // Add an employee to a department using its index
    public void addEmployee(int departmentIndex, String employeeName) {

        // Check whether the department index is valid
        if (departmentIndex >= 0 && departmentIndex < departments.size()) {
            departments.get(departmentIndex).addEmployee(employeeName);
        } else {
            System.out.println("Invalid department index.");
        }
    }

    // Display company, department, and employee details
    public void displayCompany() {
        System.out.println("Company: " + companyName);

        // Display all departments
        for (Department department : departments) {
            department.displayDepartment();
        }
    }

    // Clear departments and their employees
    public void removeCompanyData() {

        // Clear employees from every department
        for (Department department : departments) {
            department.clearEmployees();
        }

        // Remove all departments from the company
        departments.clear();

        System.out.println("Company departments and employees removed.");
    }

    public static void main(String[] args) {

        // Create a Company object
        Company company = new Company("ABC Technologies");

        // Create departments inside the company
        company.addDepartment("Development");
        company.addDepartment("Testing");

        // Add employees to the Development department
        company.addEmployee(0, "Shivangi");
        company.addEmployee(0, "Rahul");

        // Add employees to the Testing department
        company.addEmployee(1, "Priya");
        company.addEmployee(1, "Aman");

        // Display complete company details
        company.displayCompany();

        // Remove company-owned departments and employees
        company.removeCompanyData();

        // Display company after removing its data
        company.displayCompany();
    }
}

