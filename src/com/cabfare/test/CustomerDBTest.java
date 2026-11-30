package com.cabfare.main;

import com.cabfare.dao.CustomerDAO;
import com.cabfare.model.Customer;

public class CustomerDBTest {

    public static void main(String[] args) {

        Customer customer = new Customer(
                "CUS-002",
                "Aman Sharma",
                "9876543211",
                "aman@gmail.com"
        );

        CustomerDAO dao = new CustomerDAO();

        dao.insertCustomer(customer);
    }
}