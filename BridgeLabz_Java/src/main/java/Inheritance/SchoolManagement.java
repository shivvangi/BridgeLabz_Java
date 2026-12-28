
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: Person
 *
 * Explanation:
 * This program demonstrates hierarchical inheritance
 * using a school management system.
 * Person is the superclass containing common attributes
 * name and age.
 * Teacher, Student, and Staff are subclasses of Person.
 * Each subclass contains attributes specific to its role.
 * The displayRole() method is overridden by every subclass
 * to display the role and its specific information.
 * The main() method demonstrates hierarchical inheritance
 * and polymorphism using a Person array.
 */

class SchoolManagement {

    // Declare common person attributes
    protected String name;
    protected int age;

    // Create a constructor to initialize person details
    public SchoolManagement(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Display common person details
    public void displayRole() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Teacher extends SchoolManagement {

    // Declare teacher-specific attribute
    private String subject;

    // Create a constructor to initialize teacher details
    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    // Override displayRole() for Teacher
    @Override
    public void displayRole() {
        System.out.println("\nTeacher Details:");
        super.displayRole();
        System.out.println("Subject: " + subject);
    }
}

class Student extends SchoolManagement {

    // Declare student-specific attribute
    private String grade;

    // Create a constructor to initialize student details
    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    // Override displayRole() for Student
    @Override
    public void displayRole() {
        System.out.println("\nStudent Details:");
        super.displayRole();
        System.out.println("Grade: " + grade);
    }
}

class Staff extends SchoolManagement {

    // Declare staff-specific attribute
    private String department;

    // Create a constructor to initialize staff details
    public Staff(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    // Override displayRole() for Staff
    @Override
    public void displayRole() {
        System.out.println("\nStaff Details:");
        super.displayRole();
        System.out.println("Department: " + department);
    }
}

public class SchoolManagement {

    public static void main(String[] args) {

        // Create an array of Person references
        SchoolManagement[] people = new SchoolManagement[3];

        // Store different subclass objects
        people[0] = new Teacher("Dr. Sharma", 40, "Mathematics");
        people[1] = new Student("Shivangi", 22, "Final Year");
        people[2] = new Staff("Rahul", 35, "Administration");

        // Display details of all people
        for (SchoolManagement person : people) {
            person.displayRole();
        }
    }
}

