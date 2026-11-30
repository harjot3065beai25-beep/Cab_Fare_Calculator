package com.cabfare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.cabfare.model.Vehicle;

public class VehicleDAO {

    public boolean insertVehicle(Vehicle vehicle) {

        String sql = "INSERT INTO vehicles "
                + "(vehicle_id, registration_no, model, category, active) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnectionManager.getConnection()) {

            if (con == null) {
                return false;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicle.getVehicleId());
            ps.setString(2, vehicle.getRegistrationNo());
            ps.setString(3, vehicle.getModel());
            ps.setString(4, vehicle.getCategory().name());
            ps.setBoolean(5, vehicle.isActive());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle saved to database!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Vehicle insertion failed!");
            System.out.println(e.getMessage());
        }

        return false;
    }
}