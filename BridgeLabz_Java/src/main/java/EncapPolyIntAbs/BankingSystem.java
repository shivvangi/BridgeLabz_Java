
package EncapPolyIntAbs;

/*
 * Author: Shivangi Singh
 * Program: BankingSystem
 *
 * Explanation:
 * This program demonstrates abstraction, encapsulation,
 * interfaces, and polymorphism in a banking system.
 * BankAccount is an abstract class containing accountNumber,
 * holderName, and balance as private attributes.
 * It provides concrete deposit() and withdraw() methods
 * and an abstract calculateInterest() method.
 * SavingsAccount and CurrentAccount extend BankAccount
 * and implement different interest calculations.
 * Loanable is an interface that defines applyForLoan()
 * and calculateLoanEligibility().
 * Both account types implement the Loanable interface.
 * The main() method processes different account types using
 * an array of BankAccount references.
 */

interface Loanable {

    // Declare loan-related methods
    void applyForLoan(double amount);
    boolean calculateLoanEligibility(double amount);
}

abstract class BankAccount implements Loanable {

    // Declare private bank account attributes
    private long accountNumber;
    private String holderName;
    private double balance;

    // Create a constructor to initialize account details
    public BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = Math.max(0, balance);
    }

    // Getter for account number
    public long getAccountNumber() {
        return accountNumber;
    }

    // Getter for account holder name
    public String getHolderName() {
        return holderName;
    }

    // Setter for account holder name
    public void setHolderName(String holderName) {
        if (holderName != null && !holderName.trim().isEmpty()) {
            this.holderName = holderName;
        }
    }

    // Getter for account balance
    public double getBalance() {
        return balance;
    }

    // Deposit money into the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money if sufficient balance exists
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Declare abstract method to calculate interest
    public abstract double calculateInterest();

    // Display account details
    public void displayDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest());
    }
}

class SavingsAccount extends BankAccount {

    // Declare savings account interest rate
    private double interestRate;

    // Create a constructor for SavingsAccount
    public SavingsAccount(long number, String name,
                          double balance, double interestRate) {
        super(number, name, balance);
        this.interestRate = interestRate;
    }

    // Calculate savings account interest
    @Override
    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    // Check savings account loan eligibility
    @Override
    public boolean calculateLoanEligibility(double amount) {
        return amount > 0 && getBalance() >= amount * 0.25;
    }

    // Apply for a loan
    @Override
    public void applyForLoan(double amount) {
        if (calculateLoanEligibility(amount)) {
            System.out.println("Savings account loan approved.");
        } else {
            System.out.println("Savings account loan rejected.");
        }
    }
}

class CurrentAccount extends BankAccount {

    // Declare current account interest rate
    private double interestRate;

    // Create a constructor for CurrentAccount
    public CurrentAccount(long number, String name,
                          double balance, double interestRate) {
        super(number, name, balance);
        this.interestRate = interestRate;
    }

    // Calculate current account interest
    @Override
    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    // Check current account loan eligibility
    @Override
    public boolean calculateLoanEligibility(double amount) {
        return amount > 0 && getBalance() >= amount * 0.50;
    }

    // Apply for a loan
    @Override
    public void applyForLoan(double amount) {
        if (calculateLoanEligibility(amount)) {
            System.out.println("Current account loan approved.");
        } else {
            System.out.println("Current account loan rejected.");
        }
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        // Create an array of BankAccount references
        BankAccount[] accounts = new BankAccount[2];

        // Create savings and current account objects
        accounts[0] = new SavingsAccount(10001, "Rahul", 50000, 4.5);
        accounts[1] = new CurrentAccount(10002, "Shivangi", 80000, 2.0);

        // Process different bank accounts using polymorphism
        for (BankAccount account : accounts) {

            // Deposit money
            account.deposit(5000);

            // Withdraw money
            account.withdraw(2000);

            // Display account details
            account.displayDetails();

            // Apply for a loan
            account.applyForLoan(10000);
        }
    }
}

