package JavaProgrammingElements.level2;

import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take salary and bonus as input
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        // Calculate total income
        double income = salary + bonus;

        // Display total income
        System.out.println("The salary is INR " + salary +
                " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + income);

        sc.close();
    }
}