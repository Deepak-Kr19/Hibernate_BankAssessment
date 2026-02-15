package com.capg.assessment.bean;

import javax.persistence.*;

@Entity
@Table(name = "TRANSACTIONS")
public class TransactionBean {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int transactionId;

    private int accountNumber;

    private String transaction;

    public TransactionBean() {}

    public TransactionBean(int accountNumber, String transaction) {
        this.accountNumber = accountNumber;
        this.transaction = transaction;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getTransaction() {
        return transaction;
    }
}
