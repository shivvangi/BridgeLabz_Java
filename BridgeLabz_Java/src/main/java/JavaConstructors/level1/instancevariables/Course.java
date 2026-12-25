
package JavaConstructors.level1.instancevariables;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Course
 *
 * Explanation:
 * This program creates a Course class with courseName, duration,
 * and fee as instance variables and instituteName as a class
 * variable shared among all Course objects.
 * The constructor initializes the course details.
 * An instance method displayCourseDetails() displays the course
 * name, duration, fee, and institute name.
 * A static method updateInstituteName() updates the institute
 * name for all Course objects.
 * The main() method creates multiple Course objects, displays
 * their details, updates the institute name, and displays the
 * updated information. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class Course {

    // Declare instance variables to store individual course details
    private String courseName;
    private int duration;
    private double fee;

    // Declare a static class variable shared by all Course objects
    private static String instituteName = "ABC Institute";

    // Create a constructor to initialize course details
    public Course(String courseName, int duration, double fee) {
        this.courseName = courseName;
        this.duration = duration;
        this.fee = fee;
    }

    // Define an instance method to display course details
    public void displayCourseDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Fee: " + fee);
        System.out.println("Institute Name: " + instituteName);
    }

    // Define a static method to update the institute name
    public static void updateInstituteName(String newInstituteName) {
        instituteName = newInstituteName;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first course name
        System.out.println("Enter first course name: ");
        String courseName1 = sc.nextLine();

        // Ask the user to enter the first course duration
        System.out.println("Enter first course duration in months: ");
        int duration1 = sc.nextInt();

        // Ask the user to enter the first course fee
        System.out.println("Enter first course fee: ");
        double fee1 = sc.nextDouble();
        sc.nextLine();

        // Create the first Course object
        Course course1 = new Course(courseName1, duration1, fee1);

        // Ask the user to enter the second course name
        System.out.println("\nEnter second course name: ");
        String courseName2 = sc.nextLine();

        // Ask the user to enter the second course duration
        System.out.println("Enter second course duration in months: ");
        int duration2 = sc.nextInt();

        // Ask the user to enter the second course fee
        System.out.println("Enter second course fee: ");
        double fee2 = sc.nextDouble();
        sc.nextLine();

        // Create the second Course object
        Course course2 = new Course(courseName2, duration2, fee2);

        // Display course details before updating institute name
        System.out.println("\nCourse Details Before Update:");

        course1.displayCourseDetails();

        System.out.println();

        course2.displayCourseDetails();

        // Ask the user to enter a new institute name
        System.out.println("\nEnter new institute name: ");
        String newInstituteName = sc.nextLine();

        // Call the static method to update institute name
        Course.updateInstituteName(newInstituteName);

        // Display updated course details
        System.out.println("\nCourse Details After Update:");

        course1.displayCourseDetails();

        System.out.println();

        course2.displayCourseDetails();

        // Close the Scanner object
        sc.close();
    }
}

