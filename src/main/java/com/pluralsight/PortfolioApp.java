package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Valuable;

public class PortfolioApp {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Pam", "checkings", 12500);
        BankAccount account2 = new BankAccount("Gary", "savings",1500);
// try to deposit money into both accounts
        account1.deposit(100);
        account2.deposit(100);
    }
}
