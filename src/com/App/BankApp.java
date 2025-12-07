package com.App;

import java.util.*;
import com.model.Account;
import com.service.BankService;
import com.exception.*;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();
        int choice = 0;

        while (true) {
            System.out.println("\n==== BANK MENU ====");
            System.out.println("1. Create Account");
            System.out.println("2. Access Existing Account");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        bank.createAccount(name);
                        break;

                    case 2:
                        System.out.print("Enter your account number: ");
                        String accNum = sc.nextLine();
                        Account acc = bank.getAccount(accNum);
                        handleAccountMenu(sc, bank, acc);
                        break;

                    case 3:
                        System.out.println("Thank you for using our Bank App!");
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); // Clear input buffer
            }
        }
    }

    static void handleAccountMenu(Scanner sc, BankService bank, Account acc) {
        int ch = 0;
        while (true) {
            System.out.println("\n==== ACCOUNT MENU ====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Show Balance");
            System.out.println("5. Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double dep = sc.nextDouble();
                        acc.deposit(dep);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double wit = sc.nextDouble();
                        acc.withdraw(wit);
                        break;
                    case 3:
                        System.out.print("Enter receiver account number: ");
                        sc.nextLine();
                        String toAcc = sc.nextLine();
                        System.out.print("Enter amount to transfer: ");
                        double amt = sc.nextDouble();
                        bank.transfer(acc.getAccNumber(), toAcc, amt);
                        break;
                    case 4:
                        acc.showBalance();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
