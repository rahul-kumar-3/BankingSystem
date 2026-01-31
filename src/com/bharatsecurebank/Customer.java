package com.bharatsecurebank;

public class Customer {
    private String name;
    private String mobile;
    private String aadhaar;
    private Account account;

    public Customer(String name, String mobile, String aadhaar, Account account) {
        this.name = name;
        this.mobile = mobile;
        this.aadhaar = aadhaar;
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }
}
