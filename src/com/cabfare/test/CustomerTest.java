package com.cabfare.main;

import com.cabfare.model.Customer;

public class CustomerTest {

    public static void main(String[] args) {

        Customer c1 = new Customer(
            "CUS-001",
            "Harjot Singh",
            "9876543210",
            "harjot@gmail.com"
        );

        c1.displayCustomer();
    }
}