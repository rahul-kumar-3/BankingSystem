package com.bharatsecurebank;

import java.util.*;

public class BankServices implements BankOperations{
    Map<Long, Account> accounts = new HashMap<>();
    Map<Long, List<Transaction>> transactions = new HashMap<>();
    @Override
    public void createAccount(Scanner sc) {

        System.out.println("Choose Account Type:");
        System.out.println("1. Saving Account");
        System.out.println("2. Current Account");
        System.out.println("3. Exit");

        int choice = sc.nextInt();

        if(choice == 3) System.exit(0);

        System.out.print("Enter First Name: ");
        String firstName = sc.next();

        System.out.print("Enter Last Name: ");
        String lastName = sc.next();

        System.out.print("Enter Initial Deposit: ");
        double amount = sc.nextDouble();

        long accNo = AccountNumberGenrator.genrateAccountNumber();
        Account account;

        if (choice == 1) {
            account = new SavingAccount(accNo, firstName + " " + lastName, amount);
        } else if (choice == 2) {
            account = new CurrentAccount(accNo, firstName + " " + lastName, amount);
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        accounts.put(accNo, account);
        transactions.put(accNo, new ArrayList<>());

        transactions.get(accNo)
                .add(new Transaction(accNo, "ACCOUNT_OPEN", amount));

        System.out.println("\n✅ Account Created Successfully!");
        System.out.println("Account Number: " + accNo);
        System.out.println("Account Type: " + account.accountType);
        System.out.println("Balance: " + account.balance);
    }

    @Override
    public void deposite(long accountNumber, double amount){

        Account acc = accounts.get(accountNumber);

        if (acc == null) {
            System.out.println("❌ Account does not exist.");
            return;
        }

        acc.deposite(amount);
        transactions.get(accountNumber)
                .add(new Transaction(accountNumber, "DEPOSIT", amount));

        System.out.println("✅ Amount Deposited Successfully.");
    }

    @Override
    public void withdraw(long accountNumber, double amount){
        Account acc = accounts.get(accountNumber);

        if (acc == null) {
            System.out.println("❌ Invalid Account Number.");
            return;
        }

        acc.withdraw(amount);
        transactions.get(accountNumber)
                .add(new Transaction(accountNumber, "WITHDRAW", amount));
    }

    @Override
    public void transfer(long fromAcc, long toAcc, double amount) {

        Account sender = accounts.get(fromAcc);
        Account receiver = accounts.get(toAcc);

        if (sender == null || receiver == null) {
            System.out.println("❌ Invalid account number(s).");
            return;
        }

        sender.withdraw(amount);
        receiver.deposite(amount);

        transactions.get(fromAcc)
                .add(new Transaction(fromAcc, "TRANSFER_DEBIT", amount));

        transactions.get(toAcc)
                .add(new Transaction(toAcc, "TRANSFER_CREDIT", amount));

        System.out.println("✅ Transfer Successful.");
    }

    @Override
    public void checkBalance(long accountNumber){

        Account acc = accounts.get(accountNumber);

        if (acc == null) {
            System.out.println("❌ Invalid Account Number.");
            return;
        }

        System.out.println("💰 Available Balance: " + acc.balance);
    }

    @Override
    public void printStatement(long accountNumber){
        List<Transaction> statement = transactions.get(accountNumber);

        if (statement == null) {
            System.out.println("❌ Invalid Account Number.");
            return;
        }

        System.out.println("\n📜 Transaction Statement");
        for (Transaction txn : statement) {
            System.out.println(txn.getAccountNo()+", "+txn.getAmount()+", "+txn.getType()+", "+txn.getDate());
            System.out.println("---------------------------------------------------------------------");
        }
    }
}
