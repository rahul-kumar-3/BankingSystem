package com.bharatsecurebank;

public class AccountNumberGenrator {
    protected static long accountNumber = 2300000l;

    public synchronized static long genrateAccountNumber(){
        return ++accountNumber;
    }
}
