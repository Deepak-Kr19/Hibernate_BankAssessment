package com.capg.assessment.service;

import java.util.List;

import com.capg.assessment.bean.BankBean;
import com.capg.assessment.bean.TransactionBean;
import com.capg.assessment.dao.BankDAO;
import com.capg.assessment.dao.TransactionDAO;

public class BankService {

    private BankDAO dao = new BankDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public void createAccount(int accNo, String name,
                              long mobile, double balance) {

        BankBean bean =
                new BankBean(accNo, name, mobile, balance);

        dao.createAccount(bean);
        System.out.println("Account Created Successfully!");
    }

    public void showBalance(int accNo) {

        BankBean bean = dao.showAccount(accNo);

        if (bean != null)
            System.out.println("Balance: " + bean.getBalance());
        else
            System.out.println("Account Not Found!");
    }

    public void deposit(int accNo, double amount) {

        BankBean bean = dao.showAccount(accNo);

        if (bean != null) {

            bean.setBalance(bean.getBalance() + amount);
            dao.updateAccount(bean);

            transactionDAO.saveTransaction(
                    new TransactionBean(accNo,
                            "Deposited: " + amount));

            System.out.println("Deposit Successful!");
        }
    }

    public void withdraw(int accNo, double amount) {

        BankBean bean = dao.showAccount(accNo);

        if (bean != null && bean.getBalance() >= amount) {

            bean.setBalance(bean.getBalance() - amount);
            dao.updateAccount(bean);

            transactionDAO.saveTransaction(
                    new TransactionBean(accNo,
                            "Withdrawn: " + amount));

            System.out.println("Withdraw Successful!");
        }
        else
            System.out.println("Insufficient Balance!");
    }

    public void fundTransfer(int fromAcc, int toAcc, double amount) {

        BankBean sender = dao.showAccount(fromAcc);
        BankBean receiver = dao.showAccount(toAcc);

        if (sender != null && receiver != null
                && sender.getBalance() >= amount) {

            sender.setBalance(sender.getBalance() - amount);
            receiver.setBalance(receiver.getBalance() + amount);

            dao.updateAccount(sender);
            dao.updateAccount(receiver);

            transactionDAO.saveTransaction(
                    new TransactionBean(fromAcc,
                            "Transferred " + amount + " to " + toAcc));

            transactionDAO.saveTransaction(
                    new TransactionBean(toAcc,
                            "Received " + amount + " from " + fromAcc));

            System.out.println("Fund Transfer Successful!");
        }
        else
            System.out.println("Transfer Failed!");
    }

    public void printTransactions(int accNo) {

        List<TransactionBean> list =
                transactionDAO.getTransactions(accNo);

        if (list.isEmpty())
            System.out.println("No Transactions Found!");
        else
            for (TransactionBean t : list)
                System.out.println(t.getTransaction());
    }
}
