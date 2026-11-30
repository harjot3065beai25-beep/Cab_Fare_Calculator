package com.cabfare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.cabfare.model.Driver;

public class DriverDAO {

    public boolean insertDriver(Driver driver) {

        String sql = "INSERT INTO drivers "
                + "(driver_id, name, license_no, phone, vehicle_id, available) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnectionManager.getConnection()) {

            if (con == null) {
                return false;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, driver.getDriverId());
            ps.setString(2, driver.getName());
            ps.setString(3, driver.getLicenseNo());
            ps.setString(4, driver.getPhone());
            ps.setString(5, driver.getVehicleId());
            ps.setBoolean(6, driver.isAvailable());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Driver saved to database!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Driver insertion failed!");
            System.out.println(e.getMessage());
        }

        return false;
    }
}