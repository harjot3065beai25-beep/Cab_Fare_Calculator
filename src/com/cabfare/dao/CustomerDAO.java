package com.cabfare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.cabfare.model.Customer;

public class CustomerDAO {

    public boolean insertCustomer(Customer customer) {

        String sql = "INSERT INTO customers "
                + "(customer_id, full_name, phone, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnectionManager.getConnection()) {

            if (con == null) {
                return false;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getCustomerId());
            ps.setString(2, customer.getFullName());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer saved to database!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Customer insertion failed!");
            System.out.println(e.getMessage());
        }

        return false;
    }
}