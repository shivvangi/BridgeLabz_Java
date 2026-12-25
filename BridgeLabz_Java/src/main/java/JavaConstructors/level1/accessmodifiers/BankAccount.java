
package JavaConstructors.level1.accessmodifiers;

/*
 * Author: Shivangi Singh
 * Program: BankAccount
 *
 * Explanation:
 * This program creates a BankAccount class with accountNumber
 * as a public attribute, accountHolder as a protected attribute,
 * and balance as a private attribute.
 * It uses a constructor to initialize bank account details.
 * Public getter and setter methods are implemented to access
 * and modify the private balance attribute.
 * A SavingsAccount subclass is created to demonstrate how
 * public and protected attributes can be accessed through
 * inheritance.
 * The main() method creates BankAccount and SavingsAccount
 * objects, displays their details, modifies the account balance,
 * and demonstrates the use of access modifiers.
 * Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class BankAccount {

    // Declare a public attribute accessible from anywhere
    public long accountNumber;

    // Declare a protected attribute accessible within the package and subclasses
    protected String accountHolder;

    // Declare a private attribute accessible only within BankAccount class
    private double balance;

    // Create a constructor to initialize bank account details
    public BankAccount(long accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Define a public getter method to access private balance
    public double getBalance() {
        return balance;
    }

    // Define a public setter method to modify private balance
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    // Define a method to display bank account details
    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + getBalance());
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter account number
        System.out.println("Enter account number: ");
        long accountNumber = sc.nextLong();
        sc.nextLine();

        // Ask the user to enter account holder name
        System.out.println("Enter account holder name: ");
        String accountHolder = sc.nextLine();

        // Ask the user to enter account balance
        System.out.println("Enter account balance: ");
        double balance = sc.nextDouble();

        // Check whether the entered balance is valid
        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            sc.close();
            return;
        }

        // Create a BankAccount object using the entered details
        BankAccount account = new BankAccount(accountNumber, accountHolder, balance);

        // Display original bank account details
        System.out.println("\nBank Account Details:");
        account.displayDetails();

        // Ask the user to enter updated balance
        System.out.println("\nEnter updated balance: ");
        double updatedBalance = sc.nextDouble();

        // Call the setter method to modify private balance
        account.setBalance(updatedBalance);

        // Display updated bank account details
        System.out.println("\nUpdated Bank Account Details:");
        account.displayDetails();

        // Create a SavingsAccount object to demonstrate inheritance
        SavingsAccount savingsAccount =
                new SavingsAccount(accountNumber, accountHolder, updatedBalance);

        // Display inherited public and protected attributes
        System.out.println("\nSavings Account Details:");
        savingsAccount.displaySavingsDetails();

        // Close the Scanner object
        sc.close();
    }
}

// Create a subclass to demonstrate public and protected member access
class SavingsAccount extends BankAccount {

    // Create a constructor to initialize savings account details
    public SavingsAccount(long accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    // Define a method to access inherited public and protected attributes
    public void displaySavingsDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + getBalance());
    }
}

