package com.pluralsight.finance;

public class BankAccount implements Valuable {

    private String name;
    private String accountName;
    private double balance;

    public BankAccount(String name, String accountName, double balance) {
        this.name = name;
        this.accountName = accountName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public void withdraw(double amount) {
        this.balance -= amount;
    }

    @Override
    public double getValue() {
        return balance;
    }
}
