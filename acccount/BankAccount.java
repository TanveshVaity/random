import java.util.*;
public class BankAccount {
    private double balance;
    private List<String> transactionHistory = new ArrayList<>();

    public enum AccountType{
        SAVINGS,
        CURRENT
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        // rule: if amount <= 0 → throw new IllegalArgumentException("...")
        if(amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        // otherwise: add amount to balance
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
    }

    public void withdraw(double amount){
        // rule: if amount <= 0 → throw new IllegalArgumentException("...")
        if(amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if(amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        balance -= amount;
        transactionHistory.add("Withdrew: " + amount);
    }

    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        // 1. deposit 1000, print balance   → expect 1000
        acc.deposit(1000);
        System.out.println("Balance: " + acc.getBalance());
        // 2. try deposit -50, catch, print message, print balance → still 1000
        try {
            acc.deposit(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        System.out.println("Balance: " + acc.getBalance());

        try {
            acc.withdraw(500);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        System.out.println("Balance: " + acc.getBalance());

        try {
            acc.withdraw(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        try {
            acc.withdraw(1500);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        System.out.println("Balance: " + acc.getBalance());
        System.out.println("Transaction History: " + acc.getTransactionHistory());

        try {
            acc.getTransactionHistory().add("FAKE TRANSACTION");
            System.out.println("FAIL");
        } catch (UnsupportedOperationException e) {
            System.out.println("PASS");
        }
    }
}