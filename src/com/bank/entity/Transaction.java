package com.bank.entity;

import java.time.LocalDate;

//To get the transaction history we need this class
//We have two transaction 1:Debit 2. Credit
//So we need to initialize some variables : localdate, id, type, amount, final amount
public class Transaction {
    private LocalDate date;
    private String transactionId;
    private String transactionType;
    private Double transactionAmount;
    private  Double initialBalance;
    private Double finalBalance;
    private String transactionDoneByUser;

    public Transaction(LocalDate date, String transactionId, String transactionType, Double transactionAmount, Double initialBalance, Double finalBalance, String transactionDoneByUser) {
        this.date = date;
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.initialBalance = initialBalance;
        this.finalBalance = finalBalance;
        this.transactionDoneByUser =transactionDoneByUser;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Double getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(Double initialBalance) {
        this.initialBalance = initialBalance;
    }

    public Double getFinalBalance() {
        return finalBalance;
    }

    public void setFinalBalance(Double finalBalance) {
        this.finalBalance = finalBalance;
    }

    public Double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(Double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }
    public String getTransactionDoneByUser()
    {
        return transactionDoneByUser;
    }
    public void setTransactionDoneByUser(String transactionDoneByUser)
    {
        this.transactionDoneByUser = transactionDoneByUser;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "date=" + date +
                ", transactionId='" + transactionId + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", transactionAmount=" + transactionAmount +
                ", initialBalance=" + initialBalance +
                ", finalBalance=" + finalBalance +
                ", transactionDoneByUser='" + transactionDoneByUser + '\'' +
                '}';
    }
}
