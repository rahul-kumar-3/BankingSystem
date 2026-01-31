package com.bharatsecurebank;

public class CurrentAccount extends Account {
    public CurrentAccount(long accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
        this.accountType = "CURRENT";
    }

    @Override
    public double getMinimumBalance(){
        return 0;
    }

    @Override
    public double withdrawLimit(){
        return 100000;
    }
}
