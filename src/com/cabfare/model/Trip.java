package com.cabfare.model;

public class Trip {

    private String tripId;
    private String customerId;
    private String driverId;
    private String pickupLocation;
    private String destination;
    private double distance;
    private int waitingMinutes;
    private CabCategory category;
    private double totalFare;
    private TripStatus status;

    // Constructor
    public Trip(String tripId, String customerId,
                String pickupLocation, String destination,
                double distance, int waitingMinutes,
                CabCategory category, double totalFare) {

        this.tripId = tripId;
        this.customerId = customerId;
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.distance = distance;
        this.waitingMinutes = waitingMinutes;
        this.category = category;
        this.totalFare = totalFare;

        this.driverId = null;
        this.status = TripStatus.REQUESTED;
    }

    // Getters
    public String getTripId() {
        return tripId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistance() {
        return distance;
    }

    public int getWaitingMinutes() {
        return waitingMinutes;
    }

    public CabCategory getCategory() {
        return category;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public TripStatus getStatus() {
        return status;
    }

    // Assign driver
    public void assignDriver(String driverId) {
        this.driverId = driverId;
        this.status = TripStatus.ASSIGNED;
    }

    // Update trip status
    public void setStatus(TripStatus status) {
        this.status = status;
    }

    // Display trip details
    public void displayTrip() {

        System.out.println("Trip ID: " + tripId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Driver ID: " + driverId);
        System.out.println("Pickup: " + pickupLocation);
        System.out.println("Destination: " + destination);
        System.out.println("Distance: " + distance + " KM");
        System.out.println("Waiting Minutes: " + waitingMinutes);
        System.out.println("Category: " + category);
        System.out.println("Total Fare: Rs. " + totalFare);
        System.out.println("Status: " + status);
    }
}