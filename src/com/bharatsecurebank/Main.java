package com.bharatsecurebank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankServices bank = new BankServices();
        long accNo;
        double amount;
        while(true){
            System.out.println("Choose the options : ");
            System.out.println("1. Create Account.\n2. Amount Deposit.\n3. Withdraw. \n4. Transfer. \n5. Check Balance. \n6. Print Statement. \n7. Exit");
            int choice = sc.nextInt();

            switch (choice){
                case 1: bank.createAccount(sc);
                break;
                case 2:
                    System.out.println("Enter your account number : ");
                    accNo = sc.nextLong();
                    System.out.println("Enter amount : ");
                    amount = sc.nextDouble();
                    bank.deposite(accNo, amount);
                    break;
                case 3:
                    System.out.println("Enter your account number : ");
                     accNo = sc.nextLong();
                    System.out.println("Enter amount : ");
                     amount = sc.nextDouble();
                    bank.withdraw(accNo, amount);
                    break;
                case 4:
                    System.out.println("Enter your account number From : ");
                    long accNo1 = sc.nextLong();
                    System.out.println("Enter your account number To : ");
                    long accNo2 = sc.nextLong();
                    System.out.println("Enter amount : ");
                    amount = sc.nextDouble();
                    bank.transfer(accNo1,accNo2, amount);
                    break;

                case 5:
                    System.out.println("Enter your account number: ");
                    accNo = sc.nextLong();
                    bank.checkBalance(accNo);
                    break;
                case 6:
                    System.out.println("Enter your account number : ");
                    accNo = sc.nextLong();
                    bank.printStatement(accNo);
                    break;
                case  7:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}
