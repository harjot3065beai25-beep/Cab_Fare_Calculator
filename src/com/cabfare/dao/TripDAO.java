package com.cabfare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.cabfare.model.Trip;

public class TripDAO {
	public boolean completeTrip(String tripId) {

	    String sql = "UPDATE trips SET status = 'COMPLETED' "
	               + "WHERE trip_id = ? AND status != 'COMPLETED'";

	    try (Connection con = DBConnectionManager.getConnection()) {

	        if (con == null) {
	            return false;
	        }

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, tripId);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Trip completed successfully!");
	            return true;
	        }

	        System.out.println("Trip not found or already completed!");

	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }

	    return false;
	}

    public boolean insertTrip(Trip trip) {

        String sql = "INSERT INTO trips "
                + "(trip_id, customer_id, driver_id, pickup_location, "
                + "destination, distance, waiting_minutes, category, "
                + "total_fare, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnectionManager.getConnection()) {

            if (con == null) {
                return false;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, trip.getTripId());
            ps.setString(2, trip.getCustomerId());
            ps.setString(3, trip.getDriverId());
            ps.setString(4, trip.getPickupLocation());
            ps.setString(5, trip.getDestination());
            ps.setDouble(6, trip.getDistance());
            ps.setInt(7, trip.getWaitingMinutes());
            ps.setString(8, trip.getCategory().name());
            ps.setDouble(9, trip.getTotalFare());
            ps.setString(10, trip.getStatus().name());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Trip saved to database!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Trip insertion failed!");
            System.out.println(e.getMessage());
        }

        return false;
    }
}