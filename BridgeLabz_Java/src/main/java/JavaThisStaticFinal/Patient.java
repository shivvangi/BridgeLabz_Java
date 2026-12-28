
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: Patient
 *
 * Explanation:
 * This program creates a Patient class with name, age, and
 * ailment as its attributes.
 * It uses a static variable hospitalName shared among all
 * patients and a static variable totalPatients to count patients.
 * The static method getTotalPatients() displays the total
 * number of patients admitted.
 * The this keyword is used in the constructor to initialize
 * patient details.
 * The patientID is declared as final so that the unique
 * patient identifier cannot be modified after initialization.
 * The instanceof operator checks whether an object belongs
 * to the Patient class before displaying its details.
 * The main() method creates Patient objects and demonstrates
 * static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class Patient {

    // Declare a static variable shared by all patients
    private static String hospitalName = "City Hospital";

    // Declare a static variable to count total patients
    private static int totalPatients = 0;

    // Declare instance variables to store patient details
    private String name;
    private int age;
    private String ailment;

    // Declare a final variable to store unique patient ID
    private final int patientID;

    // Create a constructor to initialize patient details
    public Patient(String name, int age, String ailment, int patientID) {

        // Use this keyword to initialize instance variables
        this.name = name;
        this.age = age;
        this.ailment = ailment;
        this.patientID = patientID;

        // Increment the total patient count
        totalPatients++;
    }

    // Define a static method to display total patients
    public static void getTotalPatients() {
        System.out.println("Total Patients Admitted: " + totalPatients);
    }

    // Define a method to display patient details
    public void displayDetails() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Patient ID: " + patientID);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Ailment: " + ailment);
    }

    // Define a static method to check object type
    public static void checkPatient(Object obj) {

        // Check whether the object belongs to Patient class
        if (obj instanceof Patient) {

            // Typecast the object into Patient
            Patient patient = (Patient) obj;

            // Display patient details
            patient.displayDetails();
        } else {
            System.out.println("Object is not a Patient.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take first patient name as input
        System.out.println("Enter first patient name: ");
        String name1 = sc.nextLine();

        // Take first patient age as input
        System.out.println("Enter first patient age: ");
        int age1 = sc.nextInt();
        sc.nextLine();

        // Take first patient ailment as input
        System.out.println("Enter first patient ailment: ");
        String ailment1 = sc.nextLine();

        // Take first patient ID as input
        System.out.println("Enter first patient ID: ");
        int patientID1 = sc.nextInt();
        sc.nextLine();

        // Create the first Patient object
        Patient patient1 = new Patient(name1, age1, ailment1, patientID1);

        // Take second patient name as input
        System.out.println("\nEnter second patient name: ");
        String name2 = sc.nextLine();

        // Take second patient age as input
        System.out.println("Enter second patient age: ");
        int age2 = sc.nextInt();
        sc.nextLine();

        // Take second patient ailment as input
        System.out.println("Enter second patient ailment: ");
        String ailment2 = sc.nextLine();

        // Take second patient ID as input
        System.out.println("Enter second patient ID: ");
        int patientID2 = sc.nextInt();

        // Create the second Patient object
        Patient patient2 = new Patient(name2, age2, ailment2, patientID2);

        // Display first patient details
        System.out.println("\nFirst Patient Details:");
        checkPatient(patient1);

        // Display second patient details
        System.out.println("\nSecond Patient Details:");
        checkPatient(patient2);

        // Display total number of admitted patients
        System.out.println();
        Patient.getTotalPatients();

        // Close the Scanner object
        sc.close();
    }
}

