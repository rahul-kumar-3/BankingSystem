package com.bharatsecurebank;

public abstract class Account {
    protected long accountNumber;
    protected String holderName;
    protected  double balance;
    protected  String accountType;

    public Account(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;

    }

    public void deposite(double amount){
        if(amount <= 0){
            System.out.println("Amount should be positive.");
            return;
        }
        else{
            balance += amount;
            System.out.println("Amount Deposited Successfully!");
            return;
        }
    }

    public abstract double getMinimumBalance();
    public abstract double withdrawLimit();

    public synchronized void withdraw(double amount){
        if((this.balance - amount) >= getMinimumBalance()){
            this.balance -= amount;
            System.out.println("Rs."+amount+" debited from account "+this.accountNumber);
            return;
        }
        else {
            System.out.println("Account should have minimum balance Rs."+this.getMinimumBalance());
            return;
        }
    }



}
