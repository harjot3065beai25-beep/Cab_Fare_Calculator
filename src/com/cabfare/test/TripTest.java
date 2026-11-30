package com.cabfare.main;

import com.cabfare.model.*;

public class TripTest {

    public static void main(String[] args) {

        Trip trip = new Trip(
            "TRIP-001",
            "CUS-001",
            "Rajpura",
            "Patiala",
            10,
            5,
            CabCategory.SEDAN,
            240
        );

        trip.displayTrip();

        System.out.println("\nAssigning Driver...\n");

        trip.assignDriver("DRV-001");

        trip.displayTrip();
    }
}