package com.service;

import java.util.*;
import com.model.Account;
import com.exception.*;

public class BankService {
    private HashMap<String, Account> accounts = new HashMap<>();

    public String createAccount(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty())
            throw new InvalidNameException("Name cannot be empty!");

        String accNum = name.substring(0, 2).toUpperCase() + (int)(Math.random() * 10000);
        Account acc = new Account(name, accNum);
        accounts.put(accNum, acc);
        System.out.println("Account created successfully! Account No: " + accNum);
        return accNum;
    }

    public Account getAccount(String accNum) throws AccountNotFoundException {
        if (!accounts.containsKey(accNum))
            throw new AccountNotFoundException("Account not found!");
        return accounts.get(accNum);
    }

    public void transfer(String fromAcc, String toAcc, double amount)
            throws AccountNotFoundException, InsufficientBalanceException, InvalidAmountException {
        Account src = getAccount(fromAcc);
        Account dest = getAccount(toAcc);

        if (amount <= 0)
            throw new InvalidAmountException("Invalid amount!");

        src.withdraw(amount);
        dest.deposit(amount);
        System.out.println("Transfer successful!");
    }
}
