package JavaProgrammingElements.level1;

public class FindAge {
    public static void main(String[] args) {

        // Store Harry's birth year and the current year
        int birthYear = 2000;
        int currentYear = 2024;

        // Calculate Harry's age
        int age = currentYear - birthYear;

        // Display the calculated age
        System.out.println("Harry's age in " + currentYear + " is " + age);
    }
}