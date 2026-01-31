package com.bharatsecurebank;

import java.util.Scanner;

public interface BankOperations {
    void createAccount(Scanner sc);
    void deposite(long acountNumber, double amount);
    void withdraw(long accountNumber, double amount);
    void transfer(long accountNumber1, long accountNumber2, double amount);
    void checkBalance(long accountNumber);
    void printStatement(long accountNumber);
}
