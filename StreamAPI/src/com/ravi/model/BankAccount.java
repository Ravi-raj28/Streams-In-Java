package com.ravi.model;

import java.time.LocalDate;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String gender;
    private int age;
    private String branch;
    private double balance;
    private LocalDate accountCreatedDate;
    private boolean isActive;

    public BankAccount(String accountNumber, String accountHolder, String gender, int age,
                       String branch, double balance, LocalDate accountCreatedDate, boolean isActive) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.gender = gender;
        this.age = age;
        this.branch = branch;
        this.balance = balance;
        this.accountCreatedDate = accountCreatedDate;
        this.isActive = isActive;
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getGender() { return gender; }
    public int getAge() { return age; }
    public String getBranch() { return branch; }
    public double getBalance() { return balance; }
    public LocalDate getAccountCreatedDate() { return accountCreatedDate; }
    public boolean isActive() { return isActive; }

    @Override
    public String toString() {
        return accountHolder + " (" + accountNumber + ") - " + gender + ", " + age + " - " +
               branch + " - $" + balance + " - Created: " + accountCreatedDate +
               " - Active: " + isActive;
    }
}

