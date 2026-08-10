package org.jsp.account;

import java.util.ArrayList;
import java.util.List;

public class BankService {

    // Store all bank accounts
    private List<Account> accounts = new ArrayList<>();


    // 1. Create Account
    public void createAccount(Account account) {

        accounts.add(account);

        System.out.println("Account created successfully!");
    }


    // 2. Display All Accounts
    public void displayAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.println("----- Account Details -----");

        for (Account account : accounts) {
            System.out.println(account);
        }
    }


    // 3. Search Account
    public void searchAccount(int accountNumber) {

        boolean found = false;

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                System.out.println("Account Found!");
                System.out.println(account);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }


    // 4. Deposit Money
    public void deposit(int accountNumber, double amount) {

        boolean found = false;

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                if (amount <= 0) {
                    System.out.println("Amount must be greater than zero.");
                    return;
                }

                double newBalance = account.getBalance() + amount;

                account.setBalance(newBalance);

                System.out.println("Amount deposited successfully!");
                System.out.println("Current Balance: " + account.getBalance());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }


    // 5. Withdraw Money
    public void withdraw(int accountNumber, double amount) {

        boolean found = false;

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                if (amount <= 0) {
                    System.out.println("Amount must be greater than zero.");
                    return;
                }

                if (amount > account.getBalance()) {

                    System.out.println("Insufficient balance.");
                    return;
                }

                double newBalance = account.getBalance() - amount;

                account.setBalance(newBalance);

                System.out.println("Amount withdrawn successfully!");
                System.out.println("Current Balance: " + account.getBalance());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }


    // 6. Update Account
    public void updateAccount(int accountNumber,
                              String newName,
                              long newPhoneNumber,
                              String newAccountType) {

        boolean found = false;

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                account.setAccountHolderName(newName);
                account.setPhoneNumber(newPhoneNumber);
                account.setAccountType(newAccountType);

                System.out.println("Account updated successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }


    // 7. Delete Account
    public void deleteAccount(int accountNumber) {

        boolean found = false;

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                accounts.remove(account);

                System.out.println("Account deleted successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }


    // 8. Check Balance
    public void checkBalance(int accountNumber) {

        boolean found = false;

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                System.out.println("Account Number: " + account.getAccountNumber());
                System.out.println("Account Holder: " + account.getAccountHolderName());
                System.out.println("Current Balance: " + account.getBalance());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }
}