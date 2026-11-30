package com.cabfare.model;

public class Customer {

    private String customerId;
    private String fullName;
    private String phone;
    private String email;

    // Constructor
    public Customer(String customerId, String fullName,
                    String phone, String email) {

        this.customerId = customerId;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    // Display customer information
    public void displayCustomer() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + fullName);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}