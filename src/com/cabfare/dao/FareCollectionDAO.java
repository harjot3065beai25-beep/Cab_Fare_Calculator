package com.cabfare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FareCollectionDAO {

    public void displayTotalCollection() {

        String sql = "SELECT SUM(total_fare) AS total "
                   + "FROM trips WHERE status = 'COMPLETED'";

        try (Connection con = DBConnectionManager.getConnection()) {

            if (con == null) {
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                double total = rs.getDouble("total");

                System.out.println("\n===== FARE COLLECTION REPORT =====");
                System.out.println("Total Fare Collected: Rs. " + total);
            }

        } catch (SQLException e) {

            System.out.println("Report generation failed!");
            System.out.println(e.getMessage());
        }
    }
}