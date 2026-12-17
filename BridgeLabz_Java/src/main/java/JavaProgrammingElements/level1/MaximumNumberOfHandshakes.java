package JavaProgrammingElements.level1;

import java.util.Scanner;

public class MaximumNumberOfHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the total number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        // Calculate maximum handshakes using n * (n - 1) / 2
        int maximumHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Display the maximum possible handshakes
        System.out.println("The maximum number of handshakes is "
                + maximumHandshakes);

        input.close();
    }
}