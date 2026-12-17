package com.example.banking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;

    private String accountType;

    private double balance;

    private String branch;

    private String ifscCode;

    private String address;

    private String password;

    private boolean mobileBankingEnabled;

    private boolean passbookRequested;

    // ---- Constructors ----
    public Account() {
    }

    public Account(Long id, Long customerId, String accountType, double balance,
                   String branch, String ifscCode, String address,
                   String password, boolean mobileBankingEnabled, boolean passbookRequested) {
        this.id = id;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.branch = branch;
        this.ifscCode = ifscCode;
        this.address = address;
        this.password = password;
        this.mobileBankingEnabled = mobileBankingEnabled;
        this.passbookRequested = passbookRequested;
    }

    // ---- Getters and Setters ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isMobileBankingEnabled() {
        return mobileBankingEnabled;
    }

    public void setMobileBankingEnabled(boolean mobileBankingEnabled) {
        this.mobileBankingEnabled = mobileBankingEnabled;
    }

    public boolean isPassbookRequested() {
        return passbookRequested;
    }

    public void setPassbookRequested(boolean passbookRequested) {
        this.passbookRequested = passbookRequested;
    }
}
