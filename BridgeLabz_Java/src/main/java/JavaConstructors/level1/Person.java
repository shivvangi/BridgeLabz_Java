
package JavaConstructors.level1;

/*
 * Author: Shivangi Singh
 * Date: December 19, 2026
 * Program: Person
 *
 * Explanation:
 * This program creates a Person class with name and age as its
 * attributes. It uses a parameterized constructor to initialize
 * the details of a person.
 * A copy constructor is implemented to create a new Person object
 * by copying the attributes of another Person object.
 * A displayDetails() method displays the person's name and age.
 * The main() method takes person details as input, creates the first
 * Person object, and then creates another object using the copy
 * constructor. Finally, it displays both objects and closes the
 * Scanner object.
 */

import java.util.Scanner;

public class Person {

    // Declare private attributes to store person details
    private String name;
    private int age;

    // Parameterized constructor to initialize person details
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor to copy attributes from another Person object
    public Person(Person person) {
        this.name = person.name;
        this.age = person.age;
    }

    // Define a method to display person details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter person name
        System.out.println("Enter person name: ");
        String name = sc.nextLine();

        // Ask the user to enter person age
        System.out.println("Enter person age: ");
        int age = sc.nextInt();

        // Create the first Person object using parameterized constructor
        Person person1 = new Person(name, age);

        // Create the second Person object using the copy constructor
        Person person2 = new Person(person1);

        // Display details of the original object
        System.out.println("\nOriginal Person Details:");
        person1.displayDetails();

        // Display details of the copied object
        System.out.println("\nCopied Person Details:");
        person2.displayDetails();

        // Close the Scanner object
        sc.close();
    }
}

