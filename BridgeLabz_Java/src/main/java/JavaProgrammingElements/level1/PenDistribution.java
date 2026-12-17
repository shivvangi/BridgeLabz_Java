package JavaProgrammingElements.level1;

public class PenDistribution {
    public static void main(String[] args) {

        // Store the total number of pens and students
        int numberOfPens = 14;
        int numberOfStudents = 3;

        // Calculate pens each student receives using integer division
        int pensPerStudent = numberOfPens / numberOfStudents;

        // Calculate the remaining pens using modulus
        int remainingPens = numberOfPens % numberOfStudents;

        // Display the distribution details
        System.out.println("The pen per student is " + pensPerStudent
                + " and the remaining pens not distributed are "
                + remainingPens);
    }
}