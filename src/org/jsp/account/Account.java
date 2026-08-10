package org.jsp.account;

public class Account {

    private long accountNumber;
    private String accountHolderName;
    private long phoneNumber;
    private double balance;
    private String accountType;

    // Constructor
    public Account(long accountNumber, String accountHolderName,
                   long phoneNumber, double balance, String accountType) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getter and Setter for Account Number
    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Getter and Setter for Account Holder Name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    // Getter and Setter for Phone Number
    public long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Getter and Setter for Balance
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Getter and Setter for Account Type
    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    // toString()
    @Override
    public String toString() {
        return "Account [accountNumber=" + accountNumber
                + ", accountHolderName=" + accountHolderName
                + ", phoneNumber=" + phoneNumber
                + ", balance=" + balance
                + ", accountType=" + accountType + "]";
    }
}