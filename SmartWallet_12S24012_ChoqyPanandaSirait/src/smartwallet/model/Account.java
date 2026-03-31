
package src.smartwallet.model;

import java.util.List;
import java.util.ArrayList;

public class Account {

    private String username;
    private String name;
    private String accountType;
    private double balance;
    private List<Transaction> transactions;

    public Account(String name, String username, String accountType) {
        this.name = name;
        this.username = username;
        this.accountType = accountType;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (balance - amount < 0) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean withdrawWithFee(double amount, double fee) {
        double total = amount + fee;
        if (balance - total < 0) {
            return false;
        }
        balance -= total;
        return true;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

}
