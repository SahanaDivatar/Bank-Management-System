package org.jsp.account;

import java.util.Scanner;

public class Mainclass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService service = new BankService();

        while (true) {

            System.out.println("\n========== BANK MANAGEMENT SYSTEM ==========");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Update Account");
            System.out.println("7. Delete Account");
            System.out.println("8. Check Balance");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Please enter numbers only.");
                sc.nextLine();
                continue;
            }


            switch (choice) {

            // 1. CREATE ACCOUNT
            case 1:

                System.out.print("Enter Account Number: ");
                long accountNumber = sc.nextLong();

                System.out.print("Enter Account Holder Name: ");
                String accountHolderName = sc.next();

                System.out.print("Enter Phone Number: ");
                long phoneNumber = sc.nextLong();

                System.out.print("Enter Initial Balance: ");
                double balance = sc.nextDouble();

                System.out.print("Enter Account Type: ");
                String accountType = sc.next();

                Account account = new Account(
                        accountNumber,
                        accountHolderName,
                        phoneNumber,
                        balance,
                        accountType
                );

                service.createAccount(account);

                break;


            // 2. DISPLAY ACCOUNTS
            case 2:

                service.displayAccounts();

                break;


            // 3. SEARCH ACCOUNT
            case 3:

                System.out.print("Enter Account Number to Search: ");
                int searchNumber = sc.nextInt();

                service.searchAccount(searchNumber);

                break;


            // 4. DEPOSIT
            case 4:

                System.out.print("Enter Account Number: ");
                int depositAccount = sc.nextInt();

                System.out.print("Enter Amount to Deposit: ");
                double depositAmount = sc.nextDouble();

                service.deposit(depositAccount, depositAmount);

                break;


            // 5. WITHDRAW
            case 5:

                System.out.print("Enter Account Number: ");
                int withdrawAccount = sc.nextInt();

                System.out.print("Enter Amount to Withdraw: ");
                double withdrawAmount = sc.nextDouble();

                service.withdraw(withdrawAccount, withdrawAmount);

                break;


            // 6. UPDATE ACCOUNT
            case 6:

                System.out.print("Enter Account Number to Update: ");
                int updateAccount = sc.nextInt();

                System.out.print("Enter New Account Holder Name: ");
                String newName = sc.next();

                System.out.print("Enter New Phone Number: ");
                long newPhoneNumber = sc.nextLong();

                System.out.print("Enter New Account Type: ");
                String newAccountType = sc.next();

                service.updateAccount(
                        updateAccount,
                        newName,
                        newPhoneNumber,
                        newAccountType
                );

                break;


            // 7. DELETE ACCOUNT
            case 7:

                System.out.print("Enter Account Number to Delete: ");
                int deleteAccount = sc.nextInt();

                service.deleteAccount(deleteAccount);

                break;


            // 8. CHECK BALANCE
            case 8:

                System.out.print("Enter Account Number: ");
                int balanceAccount = sc.nextInt();

                service.checkBalance(balanceAccount);

                break;


            // 9. EXIT
            case 9:

                System.out.println("Thank you for using Bank Management System!");

                sc.close();

                System.exit(0);

                break;


            default:

                System.out.println("Invalid Choice. Please select 1-9.");

            }
        }
    }
}