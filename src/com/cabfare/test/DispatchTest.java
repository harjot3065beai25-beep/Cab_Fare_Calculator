package com.cabfare.main;

import com.cabfare.model.*;
import com.cabfare.service.DispatchService;
import com.cabfare.exception.CabBookingException;

public class DispatchTest {

    public static void main(String[] args) {

        // Create booking service
        DispatchService service = new DispatchService();

        // Create driver
        Driver driver = new Driver(
            "DRV-001",
            "Gurpreet Singh",
            "DL123456",
            "9876543210",
            "VEH-001"
        );

        // Create vehicle
        Vehicle vehicle = new Vehicle(
            "VEH-001",
            "PB65-AX-4412",
            "Maruti Dzire",
            CabCategory.SEDAN
        );

        // Create customer
        Customer customer = new Customer(
            "CUS-001",
            "Harjot Singh",
            "9876543210",
            "harjot@gmail.com"
        );

        // Register records
        service.registerDriver(driver);
        service.registerVehicle(vehicle);
        service.registerCustomer(customer);

        System.out.println("\n----- BOOKING A CAB -----\n");

        // Book trip
        try {

            Trip trip = service.bookTrip(
                "TRIP-001",
                "CUS-001",
                "Rajpura",
                "Patiala",
                10,
                5,
                CabCategory.SEDAN
            );

            trip.displayTrip();

        }
        catch (CabBookingException e) {

            System.out.println("Booking Failed: " + e.getMessage());

        }
    }
}