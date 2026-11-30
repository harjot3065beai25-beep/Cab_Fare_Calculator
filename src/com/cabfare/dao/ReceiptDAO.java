package com.cabfare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReceiptDAO {

    public boolean generateReceipt(String tripId) {

        String sql = "INSERT INTO receipts (trip_id, total_fare) "
                + "SELECT trip_id, total_fare FROM trips "
                + "WHERE trip_id = ? AND status = 'COMPLETED'";

        try (Connection con = DBConnectionManager.getConnection()) {

            if (con == null) {
                return false;
            }

            PreparedStatement ps = con.prepareStatement(
                    sql, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setString(1, tripId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    System.out.println("Receipt generated successfully!");
                    System.out.println("Receipt ID: " + rs.getInt(1));
                    System.out.println("Trip ID: " + tripId);
                }

                return true;
            } else {
                System.out.println(
                        "Receipt not generated! Trip may not be completed.");
            }

        } catch (SQLException e) {

            System.out.println("Receipt generation failed!");
            System.out.println(e.getMessage());
        }

        return false;
    }
}