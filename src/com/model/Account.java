package com.model;

public class Account {
    private String accNumber;
    private String name;
    private double balance;

    public Account(String name, String accNumber) {
        this.name = name;
        this.accNumber = accNumber;
        this.balance = 0.0;
    }

    public synchronized void deposit(double amount) throws com.exception.InvalidAmountException {
        if (amount <= 0)
            throw new com.exception.InvalidAmountException("Amount must be positive!");
        balance += amount;
        System.out.println("Amount deposited successfully! New Balance: " + balance);
    }

    public synchronized void withdraw(double amount) throws com.exception.InsufficientBalanceException {
        if (amount > balance)
            throw new com.exception.InsufficientBalanceException("Not enough balance!");
        balance -= amount;
        System.out.println("Amount withdrawn successfully! New Balance: " + balance);
    }

    public void showBalance() {
        System.out.println("Account No: " + accNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }

    // Getters
    public String getAccNumber() { return accNumber; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
}
