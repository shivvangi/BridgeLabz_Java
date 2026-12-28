
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: UniversityManagementSystem
 *
 * Explanation:
 * This program demonstrates association and aggregation
 * between Student, Professor, and Course classes.
 * The Student class maintains a list of courses in which
 * the student is enrolled.
 * The Professor class maintains a list of courses taught
 * by the professor.
 * The Course class stores course details and the professor
 * assigned to teach the course.
 * The enrollCourse() method establishes an association
 * between a student and a course.
 * The assignProfessor() method assigns a professor to a course.
 * The main() method creates students, professors, and courses,
 * establishes relationships between them, and displays
 * the university management details.
 */

import java.util.ArrayList;

class Course {

    // Declare course name
    private String courseName;

    // Store the professor assigned to the course
    private Professor professor;

    // Create a constructor to initialize course
    public Course(String courseName) {
        this.courseName = courseName;
    }

    // Assign a professor to the course
    public void assignProfessor(Professor professor) {

        // Store the professor in the course
        this.professor = professor;

        // Add this course to the professor's teaching list
        professor.addCourse(this);

        System.out.println(professor.getName()
                + " assigned to teach " + courseName);
    }

    // Return course name
    public String getCourseName() {
        return courseName;
    }

    // Display course details
    public void displayCourse() {
        System.out.println("Course Name: " + courseName);

        // Check whether a professor has been assigned
        if (professor != null) {
            System.out.println("Professor: " + professor.getName());
        } else {
            System.out.println("Professor: Not Assigned");
        }
    }
}

class Student {

    // Declare student name
    private String name;

    // Store courses enrolled by the student
    private ArrayList<Course> courses;

    // Create a constructor to initialize student
    public Student(String name) {
        this.name = name;
        courses = new ArrayList<>();
    }

    // Enroll the student in a course
    public void enrollCourse(Course course) {

        // Avoid duplicate course enrollment
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println(name + " enrolled in "
                    + course.getCourseName());
        }
    }

    // Display courses enrolled by the student
    public void displayCourses() {
        System.out.println("\nCourses enrolled by " + name + ":");

        for (Course course : courses) {
            System.out.println(course.getCourseName());
        }
    }
}

class Professor {

    // Declare professor name
    private String name;

    // Store courses taught by the professor
    private ArrayList<Course> courses;

    // Create a constructor to initialize professor
    public Professor(String name) {
        this.name = name;
        courses = new ArrayList<>();
    }

    // Return professor name
    public String getName() {
        return name;
    }

    // Add a course to the professor's teaching list
    public void addCourse(Course course) {

        // Avoid duplicate course entries
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    // Display courses taught by the professor
    public void displayCourses() {
        System.out.println("\nCourses taught by " + name + ":");

        for (Course course : courses) {
            System.out.println(course.getCourseName());
        }
    }
}

public class UniversityManagementSystem {

    public static void main(String[] args) {

        // Create Student objects
        Student student1 = new Student("Shivangi");
        Student student2 = new Student("Rahul");

        // Create Professor objects
        Professor professor1 = new Professor("Dr. Sharma");
        Professor professor2 = new Professor("Dr. Mehta");

        // Create Course objects
        Course course1 = new Course("Java Programming");
        Course course2 = new Course("Database Management");
        Course course3 = new Course("Computer Networks");

        // Assign professors to courses
        course1.assignProfessor(professor1);
        course2.assignProfessor(professor2);
        course3.assignProfessor(professor1);

        // Enroll students in multiple courses
        student1.enrollCourse(course1);
        student1.enrollCourse(course2);

        student2.enrollCourse(course1);
        student2.enrollCourse(course3);

        // Display course details
        System.out.println("\nCourse Details:");

        course1.displayCourse();
        System.out.println();

        course2.displayCourse();
        System.out.println();

        course3.displayCourse();

        // Display courses enrolled by students
        student1.displayCourses();
        student2.displayCourses();

        // Display courses taught by professors
        professor1.displayCourses();
        professor2.displayCourses();
    }
}
