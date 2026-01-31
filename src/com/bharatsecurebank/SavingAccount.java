package com.bharatsecurebank;

public class SavingAccount extends Account{
    public SavingAccount(long accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
        this.accountType = "SAVING";
    }

    @Override
    public double getMinimumBalance(){
        return 1000;
    }

    @Override
    public double withdrawLimit(){
        return 25000;
    }
}
