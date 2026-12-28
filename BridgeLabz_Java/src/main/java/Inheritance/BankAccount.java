
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: BankAccount
 *
 * Explanation:
 * This program demonstrates hierarchical inheritance.
 * BankAccount is the superclass containing accountNumber and balance.
 * SavingsAccount, CheckingAccount, and FixedDepositAccount
 * are subclasses that inherit from BankAccount.
 * Each subclass contains its own specific attributes.
 * The displayAccountType() method is overridden in every subclass
 * to display the corresponding account type and details.
 * The main() method creates different account objects and
 * demonstrates hierarchical inheritance.
 */

class BankAccount {

    // Declare common bank account attributes
    protected long accountNumber;
    protected double balance;

    // Create a constructor to initialize bank account details
    public BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Display common account details
    public void displayAccountType() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    // Declare savings account-specific attribute
    private double interestRate;

    // Create a constructor to initialize savings account
    public SavingsAccount(long accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    // Override displayAccountType() for SavingsAccount
    @Override
    public void displayAccountType() {
        System.out.println("\nSavings Account:");
        super.displayAccountType();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class CheckingAccount extends BankAccount {

    // Declare checking account-specific attribute
    private double withdrawalLimit;

    // Create a constructor to initialize checking account
    public CheckingAccount(long accountNumber, double balance, double withdrawalLimit) {
        super(accountNumber, balance);
        this.withdrawalLimit = withdrawalLimit;
    }

    // Override displayAccountType() for CheckingAccount
    @Override
    public void displayAccountType() {
        System.out.println("\nChecking Account:");
        super.displayAccountType();
        System.out.println("Withdrawal Limit: " + withdrawalLimit);
    }
}

class FixedDepositAccount extends BankAccount {

    // Declare fixed deposit-specific attribute
    private int depositDuration;

    // Create a constructor to initialize fixed deposit account
    public FixedDepositAccount(long accountNumber, double balance, int depositDuration) {
        super(accountNumber, balance);
        this.depositDuration = depositDuration;
    }

    // Override displayAccountType() for FixedDepositAccount
    @Override
    public void displayAccountType() {
        System.out.println("\nFixed Deposit Account:");
        super.displayAccountType();
        System.out.println("Deposit Duration: " + depositDuration + " months");
    }
}

public class BankAccountManagement {

    public static void main(String[] args) {

        // Create different bank account objects
        BankAccount[] accounts = new BankAccount[3];

        accounts[0] = new SavingsAccount(1001, 50000, 4.5);
        accounts[1] = new CheckingAccount(1002, 30000, 10000);
        accounts[2] = new FixedDepositAccount(1003, 100000, 12);

        // Display information of all account types
        for (BankAccount account : accounts) {
            account.displayAccountType();
        }
    }
}

