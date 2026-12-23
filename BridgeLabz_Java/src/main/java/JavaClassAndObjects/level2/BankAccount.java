
package JavaClassObjects.level2;

/*
 * Author: Shivangi Singh
 * Date: December 17, 2026
 * Program: BankAccount
 *
 * Explanation:
 * This program creates a BankAccount class with accountHolder,
 * accountNumber, and balance as its attributes. It uses a
 * constructor to initialize the bank account details entered
 * by the user.
 * A deposit() method allows the user to deposit money into the
 * account. A withdraw() method allows the user to withdraw money
 * only when sufficient balance is available.
 * A displayBalance() method displays the account details and
 * current balance. The main() method displays an ATM menu using
 * a do-while loop and switch statement to perform different
 * banking operations. Finally, it closes the Scanner object.
 */

import java.util.Scanner;

public class BankAccount {

    // Declare private attributes to store bank account details
    private String accountHolder;
    private long accountNumber;
    private double balance;

    // Create a constructor to initialize bank account attributes
    public BankAccount(String accountHolder, long accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Define a method to deposit money into the account
    public void deposit(double amount) {

        // Check whether the deposit amount is valid
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Define a method to withdraw money from the account
    public void withdraw(double amount) {

        // Check whether the withdrawal amount is valid
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount <= balance) {

            // Deduct the withdrawal amount from the balance
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    // Define a method to display current account balance
    public void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter account holder name
        System.out.println("Enter account holder name: ");
        String accountHolder = sc.nextLine();

        // Ask the user to enter account number
        System.out.println("Enter account number: ");
        long accountNumber = sc.nextLong();

        // Ask the user to enter initial balance
        System.out.println("Enter initial balance: ");
        double balance = sc.nextDouble();

        // Check whether the initial balance is valid
        if (balance < 0) {
            System.out.println("Initial balance cannot be negative.");
            sc.close();
            return;
        }

        // Create a BankAccount object using the entered details
        BankAccount account = new BankAccount(accountHolder, accountNumber, balance);

        // Declare a variable to store the user's menu choice
        int choice;

        // Display the ATM menu until the user chooses to exit
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Display Balance");
            System.out.println("4. Exit");

            // Ask the user to enter their choice
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            // Perform the operation based on the user's choice
            switch (choice) {

                case 1:
                    // Take deposit amount and call deposit() method
                    System.out.println("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 2:
                    // Take withdrawal amount and call withdraw() method
                    System.out.println("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    // Display current account details and balance
                    account.displayBalance();
                    break;

                case 4:
                    // Exit the ATM program
                    System.out.println("Thank you for using the ATM.");
                    break;

                default:
                    // Handle invalid menu choices
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        // Close the Scanner object
        sc.close();
    }
}
