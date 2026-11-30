package com.cabfare.main;

import com.cabfare.dao.TripDAO;
import com.cabfare.model.Trip;
import com.cabfare.model.CabCategory;

public class TripDBTest {

    public static void main(String[] args) {

        Trip trip = new Trip(
                "TRP-001",
                "CUS-002",
                "Chitkara University",
                "Rajpura Bus Stand",
                10,
                5,
                CabCategory.SEDAN,
                240
        );

        trip.assignDriver("DRV-001");

        TripDAO dao = new TripDAO();

        dao.insertTrip(trip);
    }
}