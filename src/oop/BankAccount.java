package oop;

/**
 * Exercise 24: BankAccount
 *
 * Problem:
 *   Build a simple BankAccount class that can hold money for a person. It should let
 *   you deposit and withdraw money safely, with checks so the balance never goes wrong.
 *
 * Approach:
 *   Keep two fields: accountHolder (name) and balance (how much money is in the account).
 *   deposit() only accepts a positive amount. withdraw() also needs a positive amount and
 *   must not let you take out more than the current balance. If a rule is broken we print a
 *   clear message and leave the balance unchanged. main() shows all three cases.
 *
 * Sample input / output:
 *   Input:  accountHolder = "Alice", starting balance = 100.0, deposit 50.0,
 *           withdraw 30.0, then try to withdraw 500.0
 *   Output:
 *     Account holder: Alice
 *     Starting balance: 100.0
 *     Deposited 50.0. New balance: 150.0
 *     Withdrew 30.0. New balance: 120.0
 *     Cannot withdraw 500.0 - not enough money. Balance is only 120.0
 *     Final balance: 120.0
 */
public class BankAccount {

    // The two pieces of information every account needs.
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double startingBalance) {
        this.accountHolder = accountHolder;
        // Don't allow an account to start with negative money.
        if (startingBalance < 0) {
            System.out.println("Starting balance cannot be negative. Setting it to 0.");
            this.balance = 0;
        } else {
            this.balance = startingBalance;
        }
    }

    // Add money to the account. The amount has to be positive.
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive. You tried: " + amount);
            return;
        }
        balance = balance + amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    // Take money out. Must be positive AND cannot be more than the balance.
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be positive. You tried: " + amount);
            return;
        }
        if (amount > balance) {
            System.out.println("Cannot withdraw " + amount
                    + " - not enough money. Balance is only " + balance);
            return;
        }
        balance = balance - amount;
        System.out.println("Withdrew " + amount + ". New balance: " + balance);
    }

    // Simple getter so other code can read the balance.
    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public static void main(String[] args) {
        // Hardcoded sample values so the program runs without any input.
        // (In a real program you could read these with a Scanner.)
        BankAccount account = new BankAccount("Alice", 100.0);

        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Starting balance: " + account.getBalance());

        // 1) A normal deposit.
        account.deposit(50.0);

        // 2) A valid withdrawal (less than the balance).
        account.withdraw(30.0);

        // 3) An over-withdrawal that should be rejected.
        account.withdraw(500.0);

        System.out.println("Final balance: " + account.getBalance());
    }
}
