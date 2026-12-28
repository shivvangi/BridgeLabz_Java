
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: School
 *
 * Explanation:
 * This program demonstrates aggregation between School and Student
 * and association between Student and Course.
 * The School class stores multiple Student objects using ArrayList.
 * Students can exist independently of a School, demonstrating
 * aggregation.
 * The Student class stores a list of Course objects representing
 * the courses in which the student is enrolled.
 * The Course class stores a list of Student objects enrolled
 * in that course.
 * The enrollCourse() method establishes a relationship between
 * a Student and a Course.
 * The displayCourses() method displays courses of a student.
 * The displayStudents() method displays students enrolled in
 * a particular course.
 * The main() method demonstrates these relationships.
 */

import java.util.ArrayList;

class Course {

    // Declare course name
    private String courseName;

    // Store students enrolled in this course
    private ArrayList<Student> students;

    // Create a constructor to initialize course
    public Course(String courseName) {
        this.courseName = courseName;
        students = new ArrayList<>();
    }

    // Add a student to this course
    public void addStudent(Student student) {

        // Avoid adding the same student more than once
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    // Return course name
    public String getCourseName() {
        return courseName;
    }

    // Display students enrolled in this course
    public void displayStudents() {
        System.out.println("\nStudents enrolled in " + courseName + ":");

        for (Student student : students) {
            System.out.println(student.getName());
        }
    }
}

class Student {

    // Declare student name
    private String name;

    // Store courses in which the student is enrolled
    private ArrayList<Course> courses;

    // Create a constructor to initialize student
    public Student(String name) {
        this.name = name;
        courses = new ArrayList<>();
    }

    // Return student name
    public String getName() {
        return name;
    }

    // Enroll the student in a course
    public void enrollCourse(Course course) {

        // Check whether the student is already enrolled
        if (!courses.contains(course)) {

            // Add course to student's course list
            courses.add(course);

            // Add student to the course's student list
            course.addStudent(this);

            System.out.println(name + " enrolled in " + course.getCourseName());
        }
    }

    // Display all courses of the student
    public void displayCourses() {
        System.out.println("\nCourses of " + name + ":");

        for (Course course : courses) {
            System.out.println(course.getCourseName());
        }
    }
}

public class School {

    // Declare school name
    private String schoolName;

    // Store students aggregated by the school
    private ArrayList<Student> students;

    // Create a constructor to initialize school
    public School(String schoolName) {
        this.schoolName = schoolName;
        students = new ArrayList<>();
    }

    // Add an existing student to the school
    public void addStudent(Student student) {
        students.add(student);
    }

    // Display students belonging to the school
    public void displayStudents() {
        System.out.println("\nStudents in " + schoolName + ":");

        for (Student student : students) {
            System.out.println(student.getName());
        }
    }

    public static void main(String[] args) {

        // Create a School object
        School school = new School("ABC School");

        // Create Student objects independently
        Student student1 = new Student("Shivangi");
        Student student2 = new Student("Rahul");

        // Create Course objects independently
        Course course1 = new Course("Java Programming");
        Course course2 = new Course("Database Management");

        // Add students to the school
        school.addStudent(student1);
        school.addStudent(student2);

        // Enroll students in multiple courses
        student1.enrollCourse(course1);
        student1.enrollCourse(course2);
        student2.enrollCourse(course1);

        // Display school students
        school.displayStudents();

        // Display courses of each student
        student1.displayCourses();
        student2.displayCourses();

        // Display students enrolled in each course
        course1.displayStudents();
        course2.displayStudents();
    }
}

