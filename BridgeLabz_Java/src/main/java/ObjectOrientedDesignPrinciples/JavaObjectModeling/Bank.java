
package ObjectOrientedDesignPrinciples.JavaObjectModeling;

/*
 * Author: Shivangi Singh
 * Program: Bank
 *
 * Explanation:
 * This program demonstrates association between Bank and Customer.
 * The Bank class stores its name and maintains a list of customers.
 * The Customer class stores customer details and account balances.
 * A customer can have multiple accounts associated with a bank.
 * The openAccount() method in Bank creates an account and
 * associates it with a customer.
 * The viewBalance() method in Customer displays account balances.
 * The main() method creates a bank and customers, opens accounts,
 * and demonstrates communication between the objects.
 */

import java.util.ArrayList;

class Account {

    // Declare account details
    private int accountNumber;
    private double balance;

    // Create a constructor to initialize account details
    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Return account number
    public int getAccountNumber() {
        return accountNumber;
    }

    // Return account balance
    public double getBalance() {
        return balance;
    }
}

class Customer {

    // Declare customer name
    private String name;

    // Store multiple accounts belonging to the customer
    private ArrayList<Account> accounts;

    // Create a constructor to initialize customer
    public Customer(String name) {
        this.name = name;
        accounts = new ArrayList<>();
    }

    // Add an account to the customer
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Display balances of all customer accounts
    public void viewBalance() {
        System.out.println("\nCustomer: " + name);

        // Iterate through all accounts
        for (Account account : accounts) {
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Balance: " + account.getBalance());
        }
    }

    // Return customer name
    public String getName() {
        return name;
    }
}

public class Bank {

    // Declare bank name
    private String bankName;

    // Store customers associated with the bank
    private ArrayList<Customer> customers;

    // Create a constructor to initialize bank
    public Bank(String bankName) {
        this.bankName = bankName;
        customers = new ArrayList<>();
    }

    // Open an account for a customer
    public void openAccount(Customer customer, int accountNumber, double balance) {

        // Create a new account
        Account account = new Account(accountNumber, balance);

        // Associate the account with the customer
        customer.addAccount(account);

        // Add customer to bank if not already present
        if (!customers.contains(customer)) {
            customers.add(customer);
        }

        System.out.println("Account opened successfully for " + customer.getName());
    }

    // Display all customers associated with the bank
    public void displayCustomers() {
        System.out.println("\nBank: " + bankName);
        System.out.println("Customers:");

        for (Customer customer : customers) {
            System.out.println(customer.getName());
        }
    }

    public static void main(String[] args) {

        // Create a Bank object
        Bank bank = new Bank("State Bank of India");

        // Create Customer objects
        Customer customer1 = new Customer("Shivangi");
        Customer customer2 = new Customer("Rahul");

        // Open multiple accounts for customers
        bank.openAccount(customer1, 1001, 25000);
        bank.openAccount(customer1, 1002, 15000);
        bank.openAccount(customer2, 1003, 30000);

        // Display customers associated with the bank
        bank.displayCustomers();

        // Customers view their account balances
        customer1.viewBalance();
        customer2.viewBalance();
    }
}
