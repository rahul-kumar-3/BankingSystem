package com.bharatsecurebank;

import java.util.Date;

public class Transaction {
    private long accountNo;
    private String type;
    private double amount;
    private Date date;

    public Transaction(long accountNo, String type, double amount) {
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.date = new Date();
    }

    public long getAccountNo() {
        return accountNo;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }
}
