package com.capg.assessment.controller;

import java.util.Scanner;
import com.capg.assessment.service.BankService;

public class BankController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        int choice;

        do {

            System.out.println("\n1.Create Account");
            System.out.println("2.Show Balance");
            System.out.println("3.Deposit");
            System.out.println("4.Withdraw");
            System.out.println("5.Fund Transfer");
            System.out.println("6.Print Transactions");
            System.out.println("7.Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Mobile: ");
                    long mobile = sc.nextLong();
                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();

                    service.createAccount(accNo, name, mobile, bal);
                    break;

                case 2:
                    service.showBalance(sc.nextInt());
                    break;

                case 3:
                    service.deposit(sc.nextInt(), sc.nextDouble());
                    break;

                case 4:
                    service.withdraw(sc.nextInt(), sc.nextDouble());
                    break;

                case 5:
                    service.fundTransfer(sc.nextInt(),
                                         sc.nextInt(),
                                         sc.nextDouble());
                    break;

                case 6:
                    service.printTransactions(sc.nextInt());
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;
            }

        } while (choice != 7);

        sc.close();
    }
}
