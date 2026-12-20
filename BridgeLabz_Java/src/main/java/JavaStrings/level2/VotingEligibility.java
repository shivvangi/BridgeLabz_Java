package JavaStrings.level2;

/*
 * Author: Shivangi Singh
 * Date: December 20, 2026
 * Program: StudentVotingEligibility
 *
 * Explanation:
 * This program generates two-digit ages for 10 students and checks whether each student is eligible to vote.
 * The generateAges() method creates an integer array and fills it with random ages from 10 through 99 using Math.random().
 * The checkVotingEligibility() method accepts the age array and creates a two-dimensional String array with each student's age and a true or false eligibility value.
 * It treats a negative age as invalid and otherwise marks the student eligible when the age is greater than or equal to 18.
 * The displayTable() method prints the age and voting eligibility columns in a readable table.
 * The main() method calls the generation, checking, and display methods in order.
 */

public class VotingEligibility {

    // Generate random two-digit ages for the requested number of students
    public static int[] generateAges(int numberOfStudents) {
        int[] ages = new int[numberOfStudents];

        // Generate an age between 10 and 99 for every student
        for (int i = 0; i < numberOfStudents; i++) {
            ages[i] = 10 + (int) (Math.random() * 90);
        }
        return ages;
    }

    // Create a table containing each age and voting eligibility
    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        // Validate each age and check whether it is at least 18
        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);
            result[i][1] = ages[i] < 0 ? "false" : String.valueOf(ages[i] >= 18);
        }
        return result;
    }

    // Display the voting eligibility table
    public static void displayTable(String[][] data) {
        System.out.printf("%-12s %s%n", "Age", "Can Vote");
        for (String[] row : data) {
            System.out.printf("%-12s %s%n", row[0], row[1]);
        }
    }

    public static void main(String[] args) {

        // Generate ages for 10 students
        int[] ages = generateAges(10);

        // Determine voting eligibility for every student
        String[][] result = checkVotingEligibility(ages);

        // Display the ages and eligibility in tabular format
        displayTable(result);
    }
}