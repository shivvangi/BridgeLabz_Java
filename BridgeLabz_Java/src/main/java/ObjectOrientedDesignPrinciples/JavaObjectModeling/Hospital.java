
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: Hospital
 *
 * Explanation:
 * This program demonstrates association and communication
 * between Hospital, Doctor, and Patient objects.
 * The Hospital class maintains lists of Doctor and Patient objects.
 * The Doctor class maintains a list of patients consulted by
 * that doctor.
 * The Patient class maintains a list of doctors consulted.
 * A doctor can consult multiple patients, and a patient can
 * consult multiple doctors.
 * The consult() method in Doctor establishes the consultation
 * relationship and displays the consultation details.
 * The main() method creates doctors and patients, establishes
 * multiple consultation relationships, and displays them.
 */

import java.util.ArrayList;

class Patient {

    // Declare patient name
    private String name;

    // Store doctors consulted by the patient
    private ArrayList<Doctor> doctors;

    // Create a constructor to initialize patient
    public Patient(String name) {
        this.name = name;
        doctors = new ArrayList<>();
    }

    // Return patient name
    public String getName() {
        return name;
    }

    // Add a doctor to the patient's doctor list
    public void addDoctor(Doctor doctor) {

        // Avoid duplicate doctor entries
        if (!doctors.contains(doctor)) {
            doctors.add(doctor);
        }
    }

    // Display doctors consulted by the patient
    public void displayDoctors() {
        System.out.println("\nDoctors consulted by " + name + ":");

        for (Doctor doctor : doctors) {
            System.out.println(doctor.getName());
        }
    }
}

class Doctor {

    // Declare doctor name and specialization
    private String name;
    private String specialization;

    // Store patients consulted by the doctor
    private ArrayList<Patient> patients;

    // Create a constructor to initialize doctor
    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
        patients = new ArrayList<>();
    }

    // Return doctor name
    public String getName() {
        return name;
    }

    // Define a consultation method to communicate with a patient
    public void consult(Patient patient) {

        // Add patient to the doctor's patient list
        if (!patients.contains(patient)) {
            patients.add(patient);
        }

        // Add doctor to the patient's doctor list
        patient.addDoctor(this);

        // Display consultation details
        System.out.println(name + " (" + specialization + ") is consulting "
                + patient.getName());
    }

    // Display all patients consulted by the doctor
    public void displayPatients() {
        System.out.println("\nPatients consulted by " + name + ":");

        for (Patient patient : patients) {
            System.out.println(patient.getName());
        }
    }
}

public class Hospital {

    // Declare hospital name
    private String hospitalName;

    // Store doctors and patients associated with hospital
    private ArrayList<Doctor> doctors;
    private ArrayList<Patient> patients;

    // Create a constructor to initialize hospital
    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
        doctors = new ArrayList<>();
        patients = new ArrayList<>();
    }

    // Add a doctor to the hospital
    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    // Add a patient to the hospital
    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    // Display hospital details
    public void displayHospital() {
        System.out.println("\nHospital: " + hospitalName);

        System.out.println("\nDoctors:");
        for (Doctor doctor : doctors) {
            System.out.println(doctor.getName());
        }

        System.out.println("\nPatients:");
        for (Patient patient : patients) {
            System.out.println(patient.getName());
        }
    }

    public static void main(String[] args) {

        // Create a Hospital object
        Hospital hospital = new Hospital("City Hospital");

        // Create Doctor objects
        Doctor doctor1 = new Doctor("Dr. Sharma", "Cardiologist");
        Doctor doctor2 = new Doctor("Dr. Mehta", "Dermatologist");

        // Create Patient objects
        Patient patient1 = new Patient("Shivangi");
        Patient patient2 = new Patient("Rahul");

        // Add doctors and patients to hospital
        hospital.addDoctor(doctor1);
        hospital.addDoctor(doctor2);
        hospital.addPatient(patient1);
        hospital.addPatient(patient2);

        // Establish multiple consultation relationships
        doctor1.consult(patient1);
        doctor1.consult(patient2);
        doctor2.consult(patient1);

        // Display hospital details
        hospital.displayHospital();

        // Display patients consulted by each doctor
        doctor1.displayPatients();
        doctor2.displayPatients();

        // Display doctors consulted by each patient
        patient1.displayDoctors();
        patient2.displayDoctors();
    }
}
