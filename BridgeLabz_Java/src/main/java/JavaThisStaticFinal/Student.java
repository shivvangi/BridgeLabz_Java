
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: Student
 *
 * Explanation:
 * This program creates a Student class with name, rollNumber,
 * and grade as its attributes.
 * It uses a static variable universityName shared among all
 * students and a static variable totalStudents to count students.
 * The static method displayTotalStudents() displays the total
 * number of students enrolled.
 * The this keyword is used in the constructor to initialize
 * student details.
 * The rollNumber is declared as final so that it cannot be
 * modified after initialization.
 * The instanceof operator checks whether an object belongs
 * to the Student class before displaying or updating grades.
 * The updateGrade() method modifies the student's grade.
 * The main() method creates a Student object and demonstrates
 * static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class Student {

    // Declare a static variable shared by all students
    private static String universityName = "ABC University";

    // Declare a static variable to count total students
    private static int totalStudents = 0;

    // Declare instance variables to store student details
    private String name;
    private String grade;

    // Declare a final variable to store unique roll number
    private final int rollNumber;

    // Create a constructor to initialize student details
    public Student(String name, int rollNumber, String grade) {

        // Use this keyword to initialize instance variables
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;

        // Increment the total student count
        totalStudents++;
    }

    // Define a static method to display total students
    public static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    // Define a method to update student grade
    public void updateGrade(String grade) {
        this.grade = grade;
        System.out.println("Grade updated successfully.");
    }

    // Define a method to display student details
    public void displayDetails() {
        System.out.println("University Name: " + universityName);
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Grade: " + grade);
    }

    // Define a static method to check object type
    public static void checkStudent(Object obj) {

        // Check whether the object belongs to Student class
        if (obj instanceof Student) {

            // Typecast the object into Student
            Student student = (Student) obj;

            // Display student details
            student.displayDetails();
        } else {
            System.out.println("Object is not a Student.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take student name as input
        System.out.println("Enter student name: ");
        String name = sc.nextLine();

        // Take roll number as input
        System.out.println("Enter roll number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();

        // Take student grade as input
        System.out.println("Enter student grade: ");
        String grade = sc.nextLine();

        // Create a Student object
        Student student = new Student(name, rollNumber, grade);

        // Display student details using instanceof
        System.out.println("\nStudent Details:");
        checkStudent(student);

        // Take updated grade as input
        System.out.println("\nEnter updated grade: ");
        String updatedGrade = sc.nextLine();

        // Check object type before updating grade
        if (student instanceof Student) {
            student.updateGrade(updatedGrade);
        }

        // Display updated student details
        System.out.println("\nUpdated Student Details:");
        checkStudent(student);

        // Display total number of students
        System.out.println();
        Student.displayTotalStudents();

        // Close the Scanner object
        sc.close();
    }
}

