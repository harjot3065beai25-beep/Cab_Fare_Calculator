package com.cabfare.main;

import com.cabfare.model.*;
import com.cabfare.service.DispatchService;
import com.cabfare.exception.CabBookingException;

public class DispatchIntegrationTest {

    public static void main(String[] args) {

        DispatchService service = new DispatchService();

        // Register existing database records in memory
        Customer customer = new Customer(
                "CUS-002",
                "Aman Sharma",
                "9876543211",
                "aman@gmail.com"
        );

        Vehicle vehicle = new Vehicle(
                "VEH-001",
                "PB65-AX-4412",
                "Maruti Dzire",
                CabCategory.SEDAN
        );

        Driver driver = new Driver(
                "DRV-001",
                "Gurpreet Singh",
                "DL123456",
                "9876543210",
                "VEH-001"
        );

        service.registerCustomer(customer);
        service.registerVehicle(vehicle);
        service.registerDriver(driver);

        // Book a trip
        try {

            Trip trip = service.bookTrip(
                    "TRP-002",
                    "CUS-002",
                    "Chitkara University",
                    "Rajpura Bus Stand",
                    10,
                    5,
                    CabCategory.SEDAN
            );

            System.out.println("\n===== BOOKING DETAILS =====");
            trip.displayTrip();

        } catch (CabBookingException e) {

            System.out.println("Booking Failed: " + e.getMessage());

        }
    }
}