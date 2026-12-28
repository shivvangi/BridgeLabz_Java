
package JavaThisStaticFinal;

/*
 * Author: Shivangi Singh
 * Program: BankAccount
 *
 * Explanation:
 * This program creates a BankAccount class with accountHolderName
 * and accountNumber as its attributes.
 * It uses a static variable bankName shared among all bank accounts
 * and a static method getTotalAccounts() to display the total number
 * of accounts created.
 * The this keyword is used in the constructor to initialize
 * accountHolderName and accountNumber.
 * The accountNumber is declared as final so that it cannot be
 * modified after initialization.
 * The instanceof operator checks whether an object belongs to
 * the BankAccount class before displaying its details.
 * The main() method creates multiple BankAccount objects and
 * demonstrates static, this, final, and instanceof features.
 */

import java.util.Scanner;

public class BankAccount {

    // Declare a static variable shared by all bank accounts
    private static String bankName = "State Bank of India";

    // Declare a static variable to count total accounts
    private static int totalAccounts = 0;

    // Declare instance variable to store account holder name
    private String accountHolderName;

    // Declare a final variable that cannot be modified
    private final long accountNumber;

    // Create a constructor to initialize account details
    public BankAccount(String accountHolderName, long accountNumber) {

        // Use this keyword to initialize instance variables
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;

        // Increment the total account count
        totalAccounts++;
    }

    // Define a static method to display total accounts
    public static void getTotalAccounts() {
        System.out.println("Total Accounts: " + totalAccounts);
    }

    // Define a method to display bank account details
    public void displayDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
    }

    // Define a static method to check object type and display details
    public static void checkAccount(Object obj) {

        // Check whether the object belongs to BankAccount class
        if (obj instanceof BankAccount) {

            // Typecast the object into BankAccount
            BankAccount account = (BankAccount) obj;

            // Display account details
            account.displayDetails();
        } else {
            System.out.println("Object is not a BankAccount.");
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Take first account holder name as input
        System.out.println("Enter first account holder name: ");
        String name1 = sc.nextLine();

        // Take first account number as input
        System.out.println("Enter first account number: ");
        long number1 = sc.nextLong();
        sc.nextLine();

        // Create the first BankAccount object
        BankAccount account1 = new BankAccount(name1, number1);

        // Take second account holder name as input
        System.out.println("Enter second account holder name: ");
        String name2 = sc.nextLine();

        // Take second account number as input
        System.out.println("Enter second account number: ");
        long number2 = sc.nextLong();

        // Create the second BankAccount object
        BankAccount account2 = new BankAccount(name2, number2);

        // Display first account details using instanceof
        System.out.println("\nFirst Account Details:");
        checkAccount(account1);

        // Display second account details using instanceof
        System.out.println("\nSecond Account Details:");
        checkAccount(account2);

        // Display total number of accounts
        System.out.println();
        BankAccount.getTotalAccounts();

        // Close the Scanner object
        sc.close();
    }
}
