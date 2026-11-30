package com.cabfare.service;

import java.util.ArrayList;
import java.util.HashMap;
import com.cabfare.exception.CabBookingException;
import com.cabfare.dao.TripDAO;

import com.cabfare.model.*;

public class DispatchService {

    // Store registered records
    private HashMap<String, Driver> drivers = new HashMap<>();
    private HashMap<String, Vehicle> vehicles = new HashMap<>();
    private HashMap<String, Customer> customers = new HashMap<>();
    private TripDAO tripDAO = new TripDAO();

    // Store all trips
    private ArrayList<Trip> trips = new ArrayList<>();

    private FareCalculator fareCalculator = new FareCalculator();

    // Register driver
    public void registerDriver(Driver driver) {
        drivers.put(driver.getDriverId(), driver);
        System.out.println("Driver registered successfully!");
    }

    // Register vehicle
    public void registerVehicle(Vehicle vehicle) {
        vehicles.put(vehicle.getVehicleId(), vehicle);
        System.out.println("Vehicle registered successfully!");
    }

    // Register customer
    public void registerCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
        System.out.println("Customer registered successfully!");
    }

    // Book a trip
    public Trip bookTrip(String tripId, String customerId,
            String pickup, String destination,
            double distance, int waitingMinutes,
            CabCategory category) throws CabBookingException {

    		// Check whether customer exists
    		if (!customers.containsKey(customerId)) {
    			throw new CabBookingException("Customer not found!");
    		}

    		// Validate distance and waiting time
    		if (distance <= 0 || waitingMinutes < 0) {
    			throw new CabBookingException("Invalid trip details!");
    		}

    		// Calculate fare
    		double fare = fareCalculator.calculateFare(
    				category, distance, waitingMinutes);

    		// Create trip
    		Trip trip = new Trip(
    				tripId, customerId, pickup, destination,
    				distance, waitingMinutes, category, fare);

    		boolean driverAssigned = false;
    		Driver assignedDriver = null;

    		// Find an available driver
    		for (Driver driver : drivers.values()) {

    			if (driver.isAvailable()) {

    				Vehicle vehicle = vehicles.get(driver.getVehicleId());

    				if (vehicle != null &&
    						vehicle.isActive() &&
    						vehicle.getCategory() == category) {

    					trip.assignDriver(driver.getDriverId());
    					driver.setAvailable(false);
    					assignedDriver = driver;
    					driverAssigned = true;
    					break;
    				}
    			}
    		}

    		// Check driver availability
    		if (!driverAssigned) {
    			throw new CabBookingException("No suitable driver available!");
    		}

    		// Store trip
    		if (tripDAO.insertTrip(trip)) {
    		    trips.add(trip);
    		    System.out.println("Trip booked successfully!");
    		    return trip;
    		} else {
    		    assignedDriver.setAvailable(true);
    		    throw new CabBookingException(
    		            "Trip could not be saved in database!");
    		}
    }

    // Display all trips
    public void displayAllTrips() {

        for (Trip trip : trips) {
            trip.displayTrip();
            System.out.println("----------------------");
        }
    }
}