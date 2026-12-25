
package JavaConstructors.level1.accessmodifiers;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Student
 *
 * Explanation:
 * This program creates a Student class with rollNumber as a
 * public attribute, name as a protected attribute, and CGPA
 * as a private attribute.
 * It uses a constructor to initialize student details.
 * Public getter and setter methods are implemented to access
 * and modify the private CGPA attribute.
 * A PostgraduateStudent subclass is created to demonstrate
 * how protected members can be accessed through inheritance.
 * The main() method creates Student and PostgraduateStudent
 * objects, displays their details, and demonstrates the use
 * of different access modifiers.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Student {

    // Declare a public attribute accessible from anywhere
    public int rollNumber;

    // Declare a protected attribute accessible within the package and subclasses
    protected String name;

    // Declare a private attribute accessible only within the Student class
    private double cgpa;

    // Create a constructor to initialize student details
    public Student(int rollNumber, String name, double cgpa) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.cgpa = cgpa;
    }

    // Define a public getter method to access private CGPA
    public double getCgpa() {
        return cgpa;
    }

    // Define a public setter method to modify private CGPA
    public void setCgpa(double cgpa) {
        if (cgpa >= 0 && cgpa <= 10) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA.");
        }
    }

    // Define a method to display student details
    public void displayDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + getCgpa());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter roll number
        System.out.println("Enter roll number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();

        // Ask the user to enter student name
        System.out.println("Enter student name: ");
        String name = sc.nextLine();

        // Ask the user to enter CGPA
        System.out.println("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        // Create a Student object using the entered details
        Student student = new Student(rollNumber, name, cgpa);

        // Display original student details
        System.out.println("\nStudent Details:");
        student.displayDetails();

        // Ask the user to enter updated CGPA
        System.out.println("\nEnter updated CGPA: ");
        double updatedCgpa = sc.nextDouble();

        // Call the setter method to modify private CGPA
        student.setCgpa(updatedCgpa);

        // Display updated student details
        System.out.println("\nUpdated Student Details:");
        student.displayDetails();

        // Create a PostgraduateStudent object to demonstrate inheritance
        PostgraduateStudent postgraduateStudent =
                new PostgraduateStudent(rollNumber, name, cgpa);

        // Display inherited protected and public attributes
        System.out.println("\nPostgraduate Student Details:");
        postgraduateStudent.displayPostgraduateDetails();

        // Close the Scanner object
        sc.close();
    }
}

// Create a subclass to demonstrate protected member access
class PostgraduateStudent extends Student {

    // Create a constructor to initialize postgraduate student details
    public PostgraduateStudent(int rollNumber, String name, double cgpa) {
        super(rollNumber, name, cgpa);
    }

    // Define a method to access inherited protected and public attributes
    public void displayPostgraduateDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + getCgpa());
    }
}

