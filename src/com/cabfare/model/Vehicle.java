package com.cabfare.model;

public class Vehicle {

    private String vehicleId;
    private String registrationNo;
    private String model;
    private CabCategory category;
    private boolean active;

    // Constructor
    public Vehicle(String vehicleId, String registrationNo,
                   String model, CabCategory category) {

        this.vehicleId = vehicleId;
        this.registrationNo = registrationNo;
        this.model = model;
        this.category = category;
        this.active = true;
    }

    // Getters
    public String getVehicleId() {
        return vehicleId;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public String getModel() {
        return model;
    }

    public CabCategory getCategory() {
        return category;
    }

    public boolean isActive() {
        return active;
    }

    // Update vehicle status
    public void setActive(boolean active) {
        this.active = active;
    }

    // Display vehicle information
    public void displayVehicle() {

        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Registration Number: " + registrationNo);
        System.out.println("Model: " + model);
        System.out.println("Category: " + category);
        System.out.println("Active: " + active);
    }
}