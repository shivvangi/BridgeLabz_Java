
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: HospitalPatientManagement
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in hospital patient management.
 * Patient is an abstract class containing patientId, name,
 * and age as private attributes.
 * It declares an abstract calculateBill() method and
 * provides a concrete getPatientDetails() method.
 * InPatient and OutPatient extend Patient and implement
 * different billing calculations.
 * MedicalRecord is an interface that defines addRecord()
 * and viewRecords().
 * Both patient subclasses implement the MedicalRecord interface.
 * Diagnosis and medical history are stored using private fields
 * and accessed through controlled methods.
 * The main() method processes different patients using
 * an array of Patient references.
 */

import java.util.ArrayList;

interface MedicalRecord {

    // Declare methods for maintaining medical records
    void addRecord(String record);
    void viewRecords();
}

abstract class Patient implements MedicalRecord {

    // Declare private patient attributes
    private int patientId;
    private String name;
    private int age;

    // Store sensitive medical information privately
    private String diagnosis;
    private ArrayList<String> medicalHistory;

    // Create a constructor to initialize patient details
    public Patient(int patientId, String name, int age, String diagnosis) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
        medicalHistory = new ArrayList<>();
    }

    // Getter for patient ID
    public int getPatientId() {
        return patientId;
    }

    // Getter for patient name
    public String getName() {
        return name;
    }

    // Getter for patient age
    public int getAge() {
        return age;
    }

    // Getter for diagnosis
    public String getDiagnosis() {
        return diagnosis;
    }

    // Add a medical record
    @Override
    public void addRecord(String record) {
        if (record != null && !record.trim().isEmpty()) {
            medicalHistory.add(record);
        }
    }

    // View all medical records
    @Override
    public void viewRecords() {
        System.out.println("Medical History:");

        // Display each medical record
        for (String record : medicalHistory) {
            System.out.println("- " + record);
        }
    }

    // Declare abstract method to calculate patient bill
    public abstract double calculateBill();

    // Display patient details
    public void getPatientDetails() {
        System.out.println("\nPatient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Total Bill: " + calculateBill());
        viewRecords();
    }
}

class InPatient extends Patient {

    // Declare inpatient-specific attributes
    private int daysAdmitted;
    private double dailyRoomCharge;
    private double treatmentCharge;

    // Create a constructor to initialize inpatient details
    public InPatient(int id, String name, int age, String diagnosis,
                     int daysAdmitted, double dailyRoomCharge,
                     double treatmentCharge) {
        super(id, name, age, diagnosis);
        this.daysAdmitted = daysAdmitted;
        this.dailyRoomCharge = dailyRoomCharge;
        this.treatmentCharge = treatmentCharge;
    }

    // Calculate inpatient bill
    @Override
    public double calculateBill() {
        return (daysAdmitted * dailyRoomCharge) + treatmentCharge;
    }
}

class OutPatient extends Patient {

    // Declare outpatient-specific attributes
    private double consultationFee;
    private double medicineCharge;

    // Create a constructor to initialize outpatient details
    public OutPatient(int id, String name, int age, String diagnosis,
                      double consultationFee, double medicineCharge) {
        super(id, name, age, diagnosis);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    // Calculate outpatient bill
    @Override
    public double calculateBill() {
        return consultationFee + medicineCharge;
    }
}

public class HospitalPatientManagement {

    public static void main(String[] args) {

        // Create an array of Patient references
        Patient[] patients = new Patient[2];

        // Create inpatient and outpatient objects
        patients[0] = new InPatient(
                101, "Rahul", 45, "Fever",
                3, 2000, 5000
        );

        patients[1] = new OutPatient(
                102, "Shivangi", 22, "Cold",
                500, 300
        );

        // Add medical records
        patients[0].addRecord("Blood test completed");
        patients[0].addRecord("Medication prescribed");

        patients[1].addRecord("General consultation completed");

        // Display patient details using polymorphism
        for (Patient patient : patients) {
            patient.getPatientDetails();
        }
    }
}
