
package JavaClassObjects.level2;

/*
 * Author: Shivangi Singh
 * Date: December 17, 2026
 * Program: Student
 *
 * Explanation:
 * This program creates a Student class with name, rollNumber, and
 * marks as its attributes. It uses a constructor to initialize
 * the student details entered by the user.
 * A calculateGrade() method calculates the grade based on the
 * marks obtained by the student. A displayDetails() method
 * displays the student's name, roll number, marks, and grade.
 * The main() method takes student details as input, creates a
 * Student object, and calls the displayDetails() method.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class StudentReport {

    // Declare private attributes to store student details
    private String name;
    private int rollNumber;
    private double marks;

    // Create a constructor to initialize student attributes
    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Define a method to calculate grade based on marks
    public char calculateGrade() {

        if (marks >= 90) {
            return 'A';
        } else if (marks >= 80) {
            return 'B';
        } else if (marks >= 70) {
            return 'C';
        } else if (marks >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    // Define a method to display student details and grade
    public void displayDetails() {
        System.out.println("Student Details:");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter student name
        System.out.println("Enter student name: ");
        String name = sc.nextLine();

        // Ask the user to enter roll number
        System.out.println("Enter roll number: ");
        int rollNumber = sc.nextInt();

        // Ask the user to enter marks
        System.out.println("Enter marks: ");
        double marks = sc.nextDouble();

        // Check whether the entered marks are valid
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks. Enter marks between 0 and 100.");
        } else {

            // Create a Student object using the entered details
            Student student = new Student(name, rollNumber, marks);

            // Call the method to display student details and grade
            student.displayDetails();
        }

        // Close the Scanner object
        sc.close();
    }
}
