
package javaProgrammingElement;

public class VariablesAndDataTypes {

    public static void main(String[] args) {

        // Integer data types: Used to store whole numbers

        byte age = 22;                  // Stores small integers (-128 to 127)
        short year = 2026;              // Stores integers within the short range
        int salary = 50000;             // Commonly used for whole numbers
        long population = 8000000000L;  // L suffix indicates a long literal

        // Floating-point data types: Used to store decimal numbers

        float percentage = 85.5f;       // f suffix indicates a float literal
        double price = 999.99;          // Default type for decimal literals

        // Character and Boolean data types

        char grade = 'A';               // Stores a single character in single quotes
        boolean isJavaFun = true;       // Stores either true or false

        // Displaying the values of all declared variables
        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Salary: " + salary);
        System.out.println("Population: " + population);
        System.out.println("Percentage: " + percentage);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Is Java Fun? " + isJavaFun);
    }
}
