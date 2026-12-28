
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: University
 *
 * Explanation:
 * This program demonstrates composition between University
 * and Department and aggregation between Department and Faculty.
 * The University class contains multiple Department objects.
 * Departments are created and managed by the University.
 * The Faculty class represents faculty members who can exist
 * independently of a particular department.
 * The Department class maintains a list of Faculty objects.
 * The addDepartment() method creates a department inside
 * the University.
 * The addFaculty() method adds an existing Faculty object
 * to a department.
 * The removeUniversityData() method removes all departments
 * owned by the University.
 * Faculty objects can still exist independently after
 * departments are removed.
 */

import java.util.ArrayList;

class Faculty {

    // Declare faculty details
    private String name;
    private String subject;

    // Create a constructor to initialize faculty
    public Faculty(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    // Display faculty details
    public void displayFaculty() {
        System.out.println("Faculty Name: " + name);
        System.out.println("Subject: " + subject);
    }
}

class Department {

    // Declare department name
    private String departmentName;

    // Store existing Faculty objects
    private ArrayList<Faculty> faculties;

    // Create a constructor to initialize department
    public Department(String departmentName) {
        this.departmentName = departmentName;
        faculties = new ArrayList<>();
    }

    // Add an existing Faculty object to the department
    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    // Display department and its faculty members
    public void displayDepartment() {
        System.out.println("\nDepartment: " + departmentName);

        for (Faculty faculty : faculties) {
            faculty.displayFaculty();
        }
    }
}

public class University {

    // Declare university name
    private String universityName;

    // Store departments owned by the university
    private ArrayList<Department> departments;

    // Create a constructor to initialize university
    public University(String universityName) {
        this.universityName = universityName;
        departments = new ArrayList<>();
    }

    // Create and add a department to the university
    public void addDepartment(String departmentName) {
        Department department = new Department(departmentName);
        departments.add(department);
    }

    // Add a faculty member to a particular department
    public void addFaculty(int departmentIndex, Faculty faculty) {

        // Check whether department index is valid
        if (departmentIndex >= 0 && departmentIndex < departments.size()) {
            departments.get(departmentIndex).addFaculty(faculty);
        } else {
            System.out.println("Invalid department index.");
        }
    }

    // Display university details
    public void displayUniversity() {
        System.out.println("University: " + universityName);

        // Display all departments
        for (Department department : departments) {
            department.displayDepartment();
        }
    }

    // Remove all departments owned by the university
    public void removeUniversityData() {
        departments.clear();
        System.out.println("\nAll university departments have been removed.");
    }

    public static void main(String[] args) {

        // Create a University object
        University university = new University("ABC University");

        // Create Faculty objects independently
        Faculty faculty1 = new Faculty("Dr. Sharma", "Computer Science");
        Faculty faculty2 = new Faculty("Dr. Mehta", "Mathematics");
        Faculty faculty3 = new Faculty("Dr. Singh", "Physics");

        // Create departments inside the university
        university.addDepartment("Computer Science");
        university.addDepartment("Mathematics");

        // Add existing faculty members to departments
        university.addFaculty(0, faculty1);
        university.addFaculty(0, faculty3);
        university.addFaculty(1, faculty2);

        // Display university details
        university.displayUniversity();

        // Remove university-owned departments
        university.removeUniversityData();

        // Faculty objects can still be accessed independently
        System.out.println("\nFaculty members still exist independently:");

        faculty1.displayFaculty();
        faculty2.displayFaculty();
        faculty3.displayFaculty();
    }
}

