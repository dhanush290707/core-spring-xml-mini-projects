package com.bank.model;

public class Customer {

    private String customerId;
    private String name;
    private Account account;

    // Constructor
    public Customer(String customerId, String name, Account account) {
        this.customerId = customerId;
        this.name = name;
        this.account = account;
    }

    // Print method
    public void print() {
        System.out.println(customerId + " | " + name + " | " + account);
    }
}
