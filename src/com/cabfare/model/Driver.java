package com.cabfare.model;

public class Driver {

    private String driverId;
    private String name;
    private String licenseNo;
    private String phone;
    private String vehicleId;
    private boolean available;

    public Driver(String driverId, String name, String licenseNo,
                  String phone, String vehicleId) {

        this.driverId = driverId;
        this.name = name;
        this.licenseNo = licenseNo;
        this.phone = phone;
        this.vehicleId = vehicleId;
        this.available = true;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public String getPhone() {
        return phone;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayDriver() {

        System.out.println("Driver ID: " + driverId);
        System.out.println("Name: " + name);
        System.out.println("License Number: " + licenseNo);
        System.out.println("Phone: " + phone);
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Available: " + available);
    }
}